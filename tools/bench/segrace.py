import sys,re,collections
SKIP=int(sys.argv[2]) if len(sys.argv)>2 else 30000
segs=[];cur=None
for l in open(sys.argv[1],errors='replace'):
    if l.startswith('[manager') and 'Gán 1 tài khoản vào nhóm' in l:
        cur={'arm':l.split('nhóm ')[-1].strip().rstrip('.'),'ev':[]}; segs.append(cur)
    elif l.startswith('[ftrace] ') and cur is not None:
        p=l.split(); cur['ev'].append((int(p[1]),p[2],' '.join(p[3:])))
M=lambda s:int(re.search(r'mob=(-?\d+)',s).group(1))
arms=collections.defaultdict(lambda:collections.Counter())
for sg in segs:
    ev=sg['ev']
    if not ev or sg['arm']=='Bench idle': continue
    t0=ev[0][0]+SKIP
    cur={};out=[];state='';states=[]
    for t,k,s in ev:
        if k=='STATE': state=s; states.append((t,s))
        if k=='LIVE': cur[M(s)]={'m':M(s),'live':t,'fire':0,'exp':0,'st':collections.Counter()}
        elif k=='FIRE' and M(s) in cur: cur[M(s)]['fire']+=1
        elif k=='EXP':
            m=M(s)
            if m in cur: cur[m]['exp']=1
            else:
                for c in out[-4:]:
                    if c['m']==m and t-c['die']<400: c['exp']=1
        elif k=='DIE' and M(s) in cur:
            c=cur.pop(M(s)); c['die']=t
            if c['live']>=t0: out.append(c)
    # state during each missed spawn's life
    import bisect
    st_t=[x[0] for x in states]
    for c in out:
        j=bisect.bisect_right(st_t,c['live'])-1
        s0=states[j][1] if j>=0 else ''
        c['why']=s0.split(':')[0] + (':'+s0.split(':')[1] if s0.startswith('paused') or s0.startswith('zone') else '')
    n=len(out); won=sum(c['exp'] for c in out); fired=sum(1 for c in out if c['fire'])
    why=collections.Counter(c['why'] for c in out if not c['fire'])
    dur=(ev[-1][0]-t0)/60000
    print(f"{sg['arm']:8} {dur:4.1f}m spawns {n:4} won {won:4} ({100*won/max(1,n):3.0f}%) fired {100*fired/max(1,n):3.0f}%  lost-fired {fired-won-sum(1 for c in out if c['exp'] and not c['fire'])}  notfired-state {dict(why.most_common(5))}")
    a=arms[sg['arm']]; a['n']+=n; a['won']+=won; a['fired']+=fired
print('--- per arm')
for k,a in arms.items(): print(f"{k:8} spawns {a['n']} won {100*a['won']/max(1,a['n']):.0f}% fired {100*a['fired']/max(1,a['n']):.0f}%")
