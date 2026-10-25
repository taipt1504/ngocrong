import sys,re,collections
d=[];h=collections.Counter();per=collections.defaultdict(list)
for fn in sys.argv[1:]:
    die={}
    for l in open(fn,errors='replace'):
        if not l.startswith('[ftrace] '): continue
        p=l.split();k=p[2]
        if k not in('DIE','LIVE'): continue
        m=int(re.search(r'mob=(-?\d+)',l).group(1));t=int(p[1])
        if k=='DIE': die[m]=t
        elif m in die:
            x=t-die.pop(m)
            if 0<x<8000: d.append(x);per[m].append(x)
d.sort();print('n',len(d),'p5/25/50/75/95',[d[int(len(d)*q)] for q in(.05,.25,.5,.75,.95)])
for b in range(0,3000,100): h[b]=sum(1 for x in d if b<=x<b+100)
print(' '.join('%d:%d'%(b,h[b]) for b in range(0,3000,100)))
