import sys,re,collections
for fn in sys.argv[1:]:
    pos={};n=collections.Counter();life=collections.defaultdict(list);live={}
    tele=0;fires=0;last=None;gaps=[]
    for l in open(fn,errors='replace'):
        if not l.startswith('[ftrace] '): continue
        p=l.split();t=int(p[1]);k=p[2]
        if k=='LIVE':
            m=int(re.search(r'mob=(-?\d+)',l).group(1));x,y=map(int,re.search(r'at=(-?\d+),(-?\d+)',l).groups())
            pos[m]=(x,y);n[m]+=1;live[m]=t
        elif k=='DIE':
            m=int(re.search(r'mob=(-?\d+)',l).group(1))
            if m in live: life[m].append(t-live.pop(m))
        elif k=='TELE':
            if last: gaps.append(t-last)
            last=t;tele+=1
        elif k=='FIRE': fires+=1
    print(fn.split('/')[-1],'mobs',len(pos),'spawns',sum(n.values()),'tele',tele,'fires',fires)
    ps=sorted(pos.values());print(' pts',ps)
    for R in (100,150,250):
        best=max(((sum(1 for q in ps if abs(q[0]-p[0])<=R and abs(q[1]-p[1])<=R)),p) for p in ps)
        print(' R',R,'best cover',best)
    print(' spawns/mob',dict(n))
