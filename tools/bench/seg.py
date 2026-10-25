import sys,statistics as st,datetime
# per-segment deltas: a segment = rows between two "Gán ... vào nhóm" lines
SKIP=int(sys.argv[2]) if len(sys.argv)>2 else 45
lines=open(sys.argv[1]).read().splitlines()
segs=[];cur=None;h=None
for l in lines:
    if l.startswith('[bench] time'): h=l[8:].split(','); continue
    if l.startswith('[manager') and 'Gán 1 tài khoản vào nhóm' in l:
        cur={'arm':l.split('nhóm ')[-1].rstrip('.'),'rows':[]}; segs.append(cur); continue
    if l.startswith('[bench] ') and cur is not None and h:
        cur['rows'].append(dict(zip(h,l[8:].split(','))))
def num(x):
    try: return float(x)
    except: return None
T=lambda d: datetime.datetime.strptime(d['time'],'%H:%M:%S')
res=[]
for i,s in enumerate(segs):
    rs=[d for d in s['rows'] if num(d.get('farm.kills')) is not None]
    if s['arm']=='Bench idle' or len(rs)<3: continue
    t0=T(rs[0]); rs=[d for d in rs if (T(d)-t0).seconds>=SKIP]
    # cut at first death
    d0=num(rs[0]['deaths']) if rs else None
    cut=[];dead=False
    for d in rs:
        if num(d['deaths'])!=d0: dead=True;break
        cut.append(d)
    rs=cut
    if len(rs)<2: continue
    a,b=rs[0],rs[-1]; m=(T(b)-T(a)).seconds/60
    dl=lambda k:(num(b.get(k)) or 0)-(num(a.get(k)) or 0)
    med=lambda k:st.median([num(d[k]) for d in rs if num(d.get(k)) not in (None,-1,0)] or [0])
    r=dict(i=i,arm=s['arm'],start=a['time'],min=m,dead=dead,
      tn=dl('tnGain')/m,pw=dl('powerGain')/m,landed=dl('farm.landed')/m,wasted=dl('farm.wasted')/m,
      tags=dl('farm.tags')/m,last=dl('farm.lastHits')/m,players=st.mean([num(d['players']) for d in rs]),
      idle=st.mean([num(d['farm.idle']) for d in rs if (num(d.get('farm.idle')) or -1)>=0] or [-1]),
      cast=med('farm.castMs'),zones='/'.join(sorted(set(d['zone'] for d in rs))))
    res.append(r)
print(f"{'arm':22} {'start':8} {'min':>4} {'TN/m':>7} {'SM/m':>7} {'land':>5} {'waste':>5} {'tags':>5} {'last':>5} {'pl':>4} {'idle':>4} {'cast':>4} zone")
for r in res:
    print(f"{r['arm'][:22]:22} {r['start']} {r['min']:4.1f} {r['tn']/1e3:6.0f}k {r['pw']/1e3:6.0f}k {r['landed']:5.1f} {r['wasted']:5.1f} {r['tags']:5.1f} {r['last']:5.1f} {r['players']:4.1f} {r['idle']:4.0f} {r['cast']:4.0f} {r['zones']}{' DEAD' if r['dead'] else ''}")
arms={}
for r in res: arms.setdefault(r['arm'],[]).append(r)
print('--- per arm (time-weighted)')
for a,L in arms.items():
    M=sum(r['min'] for r in L); w=lambda k:sum(r[k]*r['min'] for r in L)/M
    print(f"{a[:22]:22} n={len(L)} {M:5.1f}min TN/m={w('tn')/1e3:.0f}k SM/m={w('pw')/1e3:.0f}k landed/m={w('landed'):.1f} tags/m={w('tags'):.1f} wasted/m={w('wasted'):.1f} players={w('players'):.1f}")
