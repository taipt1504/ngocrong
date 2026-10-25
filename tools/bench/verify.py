import sys,re,collections
# Per arm, two independent counts of "spawns we hit":
#  A = an EXP booked to the mob during its life (what segrace counts),
#  B = an HP drop (or the death) on the mob 40-600 ms after one of our SENT to it, during its life.
# Plus ceiling (share of deaths living > lead), lead = median cast + median RTT, and EXP per minute.
SKIP=30000
segs=[];cur=None
for l in open(sys.argv[1],errors='replace'):
    if l.startswith('[manager') and 'Gán 1 tài khoản vào nhóm' in l:
        cur={'arm':l.split('nhóm ')[-1].strip().rstrip('.'),'ev':[]}; segs.append(cur)
    elif l.startswith('[ftrace] ') and cur is not None:
        p=l.split(); cur['ev'].append((int(p[1]),p[2],' '.join(p[3:])))
M=lambda s:int(re.search(r'mob=(-?\d+)',s).group(1))
def med(v): v=sorted(v); return v[len(v)//2] if v else -1
arms=collections.defaultdict(collections.Counter); armv=collections.defaultdict(lambda:collections.defaultdict(list))
for sg in segs:
    ev=sg['ev']
    if not ev or sg['arm']=='Bench idle': continue
    t0=ev[0][0]+SKIP; live={}; sent=collections.defaultdict(list); fire={}; cast=[]; rtt=[]; exp=0
    out=[]; ours=[]; lastexp=-1
    for t,k,s in ev:
        if k=='LIVE': m=M(s); live[m]={'t':t,'A':0,'B':0}; sent[m]=[]
        elif k=='FIRE': fire[M(s)]=t
        elif k=='SENT':
            m=M(s); sent[m].append(t)
            if m in fire: cast.append(t-fire[m])
        elif k=='EXP':
            lastexp=t
            g=re.search(r'sentAgo=(-?\d+)',s); m=M(s)
            if g and int(g.group(1))>0: rtt.append(int(g.group(1)))
            if t>=t0: exp+=int(re.search(r'\+(\d+)',s).group(1))
            if m in live: live[m]['A']=1
        elif k=='HP':
            m=M(s); a_,b_=map(int,re.search(r'(\d+)->(\d+)',s).groups())
            if m in live and b_<a_:
                d=a_-b_
                if lastexp==t: ours.append(d)   # a drop on the same frame as an EXP is ours
                od=med(ours[-30:]) if len(ours)>=5 else -1
                # ours: 40-600 ms after one of our packets to it, and our damage (or the last HP when it dies)
                if any(40<=t-x<=600 for x in sent[m] if x>=live[m]['t']) and od>0 and (0.7*od<=d<=1.3*od or b_==0 and d<=1.3*od):
                    live[m]['B']=1
        elif k=='DIE':
            m=M(s)
            if m in live:
                if k=='DIE':
                    c=live.pop(m); c['life']=t-c['t']
                    if c['t']>=t0: out.append(c)
    a=arms[sg['arm']]; lead=med(cast)+med(rtt)
    a['n']+=len(out); a['A']+=sum(c['A'] for c in out); a['B']+=sum(c['B'] for c in out); a['AB']+=sum(c['A'] or c['B'] for c in out)
    a['ceil']+=sum(1 for c in out if c['life']>lead or c['A']); a['ms']+=ev[-1][0]-t0; a['exp']+=exp
    armv[sg['arm']]['cast']+=cast; armv[sg['arm']]['rtt']+=rtt
    print('%-6s spawns %4d  A(exp) %3.0f%%  B(hp) %3.0f%%  ceiling %3.0f%%  lead %d  exp/min %dk' % (sg['arm'],len(out),100*sum(c['A'] for c in out)/max(1,len(out)),100*sum(c['B'] for c in out)/max(1,len(out)),100*sum(1 for c in out if c['life']>lead or c['A'])/max(1,len(out)),lead,exp*60000/max(1,ev[-1][0]-t0)/1000))
print('--- per arm')
for k,a in arms.items():
    n=max(1,a['n'])
    print('%-6s spawns %4d  A %3.0f%%  B %3.0f%%  A|B %3.0f%%  ceiling %3.0f%%  cast %d rtt %d  exp/min %dk' % (k,a['n'],100*a['A']/n,100*a['B']/n,100*a['AB']/n,100*a['ceil']/n,med(armv[k]['cast']),med(armv[k]['rtt']),a['exp']*60000/max(1,a['ms'])/1000))
