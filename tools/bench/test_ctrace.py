"""python3 -I tools/bench/test_ctrace.py: ctrace.py's per-map figures on a made-up log (no real run, no names)."""
import contextlib
import io
import os
import sys
import tempfile
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import ctrace  # noqa: E402

HEAD = ('H,sent,owner,variant,kind,mob,tpl,hp,hpPct,dx,dy,skill,lvl,cdLeft,since,comp,aliveMobs,players,hpMs,expMs,'
        'exp,diedMs,killExp,cdsync,class,rtt,otherExp,capped')


def a_line(exp, cls='LANDED', variant='kt-st'):
    return ('A,1000,farm,%s,m,3,10,500,50,10,0,1,7,0,500,0,2,1,100,200,%d,-1,0,0,%s,200,0,0'
            % (variant, exp, cls))


BENCH = '[bench] time,slot,mapId,sec,zone,mobs,tnGain,others,farm.state,farm.landed,combat.variant'


def row(sec, mp, zone, mobs, tn, landed, state='hit'):
    return '[bench] 06:00:%02d,0,%d,%d,%d,%d/8,%d,somebody,%s,%d,kt-st' % (sec % 60, mp, sec, zone, mobs, tn, state,
                                                                         landed)


class CtraceTest(unittest.TestCase):
    def run_on(self, lines):
        with tempfile.TemporaryDirectory() as d:
            fn = os.path.join(d, 'step.log')
            with open(fn, 'w', encoding='utf-8') as f:
                f.write('\n'.join(lines) + '\n')
            out = io.StringIO()
            with contextlib.redirect_stdout(out):
                ctrace.main([fn])
            return out.getvalue()

    def test_landed_hits_and_tn_split_by_map_and_zone(self):
        out = self.run_on([
            BENCH,
            row(0, 94, 15, 2, 0, 0),
            row(60, 94, 15, 2, 600000, 60),     # map 94: 60 hits, 600 k TN in a minute, 2 alive mobs
            row(120, 27, 0, 4, 600000, 60),     # the change to map 27: left out
            row(180, 27, 0, 4, 603000, 160),    # map 27: 100 hits for 3 k TN, 4 alive mobs
        ])
        self.assertIn('map 94         1.0 min: landed/min 60.0  landed per alive-mob-min 30.00  TN/min 600000', out)
        self.assertIn('TN per landed hit 10000', out)
        self.assertIn('map 27:0       1.0 min: landed/min 100.0', out)
        self.assertIn('TN per landed hit 30', out)
        self.assertNotIn('somebody', out)  # the others column is never printed

    def test_exp_per_landed_hit_mean_and_median(self):
        out = self.run_on(['[ctrace] ' + HEAD] + ['[ctrace] ' + a_line(e) for e in (8000, 9000, 13000)]
                          + ['[ctrace] ' + a_line(0, 'STOLEN')])
        self.assertIn('exp per landed hit: n=3 mean 10000 median 9000', out)


    def test_outcomes_by_own_hp_at_send(self):
        def at(t, cls):
            return '[ctrace] ' + a_line(9000 if cls == 'LANDED' else 0, cls).replace('A,1000,', 'A,%d,' % t, 1)
        out = self.run_on(['[ftrace] 500 MEHP -1->300000/300000', '[ctrace] ' + HEAD, at(1000, 'LANDED'),
                           '[ftrace] 1500 MEHP 300000->1/300000', at(2000, 'NO_EXP_OTHER'), at(2500, 'NO_EXP_OTHER')])
        self.assertIn('by own HP at send (MEHP lines):', out)
        self.assertIn('me20+%         n=1      LANDED 100%', out)
        self.assertIn('me<5%          n=2      LANDED 0%  DEAD_BEFORE 0%  STOLEN 0%  NO_EXP_OTHER 100%', out)


if __name__ == '__main__':
    unittest.main()
