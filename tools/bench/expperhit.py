import sys,re,collections
D=collections.defaultdict(list)
for fn in sys.argv[1:]:
    ev=[]
    for l in open(fn,errors='replace'):
        if l.startswith('[ftrace] '): p=l.split();ev.append((int(p[1]),p[2],l))
    for i,(t,k,l) in enumerate(ev):
        if k!='EXP': continue
        e=int(re.search(r'EXP \+(\d+)',l).group(1))
        if e>=120000: continue
        m=re.search(r'mob=(-?\d+)',l).group(1)
        for t2,k2,l2 in ev[i:i+4]:
            if k2=='HP' and 'mob='+m+' ' in l2:
                a,b,mx=map(int,re.search(r'(\d+)->(\d+)/(\d+)',l2).groups());d=a-b
                key='<20k' if d<20000 else '<60k' if d<60000 else '<150k' if d<150000 else '<250k' if d<250000 else '>=250k'
                D[key].append(e);break
for k in ('<20k','<60k','<150k','<250k','>=250k'):
    v=sorted(D[k])
    if v: print('damage',k,'n',len(v),'exp p25/50/75',v[len(v)//4],v[len(v)//2],v[len(v)*3//4])
