import sys,re
# Replay spawn LIVE/DIE times (as seen by the client) against hit-scheduling policies. One cast every H ms; a hit wins
# the spawn when sent at least LEAD ms (cast + RTT) before the death we saw. Deaths come from the trace (others' kills).
H=int(sys.argv[1]); LEAD=int(sys.argv[2]); REACT=5
for fn in sys.argv[3:]:
    ev=[]
    for l in open(fn,errors='replace'):
        if l.startswith('[ftrace] '):
            p=l.split()
            if p[2] in('LIVE','DIE'): ev.append((int(p[1]),p[2],int(re.search(r'mob=(-?\d+)',l).group(1))))
    cur={}; sp=[]
    for t,k,m in ev:
        if k=='LIVE': cur[m]=t
        elif k=='DIE' and m in cur: sp.append((cur.pop(m),t,m))
    sp.sort()
    res={}
    for pol in ('oracle-EDF','tag-oldest','tag-newest','finish3'):
        t=sp[0][0]; won=set(); i=0; live=[]; hits={}
        end=sp[-1][1]; cur_target=None
        while t<end:
            while i<len(sp) and sp[i][0]+REACT<=t: live.append(i); i+=1
            live=[j for j in live if sp[j][1]-LEAD>=t]   # still winnable/hittable
            cand=[j for j in live if j not in won]
            pick=None
            if pol=='finish3':
                if cur_target in live and hits.get(cur_target,0)<3: pick=cur_target
                elif live: pick=min(live,key=lambda j:sp[j][0])
            elif cand:
                if pol=='oracle-EDF': pick=min(cand,key=lambda j:sp[j][1])
                elif pol=='tag-oldest': pick=min(cand,key=lambda j:sp[j][0])
                else: pick=max(cand,key=lambda j:sp[j][0])
            if pick is None:
                nxt=sp[i][0]+REACT if i<len(sp) else end
                t=max(t+1,nxt); continue
            won.add(pick); hits[pick]=hits.get(pick,0)+1; cur_target=pick; t+=H
        res[pol]=100*len(won)/len(sp)
    print(fn,len(sp),' '.join('%s %.0f%%'%(k,v) for k,v in res.items()))
