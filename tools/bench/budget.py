import sys,re,collections
# Per spawn (LIVE seen -> DIE seen): life length, our react (LIVE->first FIRE), cast (FIRE->SENT), rtt (SENT->EXP),
# first other hit (LIVE -> first HP drop not ours). Then: share of spawns with life > x, the ceiling for a reaction x.
def q(v,p): v=sorted(v); return v[min(len(v)-1,int(len(v)*p))] if v else None
for fn in sys.argv[1:]:
    ev=[]
    for l in open(fn,errors='replace'):
        if l.startswith('[ftrace] '):
            p=l.split(); ev.append((int(p[1]),p[2],' '.join(p[3:])))
    M=lambda s:int(re.search(r'mob=(-?\d+)',s).group(1))
    cur={}; out=[]; lastsent={}; react=[]; cast=[]; rtt=[]
    lastfire=None
    for t,k,s in ev:
        if k=='LIVE': cur[M(s)]={'live':t,'fire':None,'other':None,'won':0}
        elif k=='FIRE':
            m=M(s); lastfire=(m,t)
            if m in cur and cur[m]['fire'] is None: cur[m]['fire']=t; react.append(t-cur[m]['live'])
        elif k=='SENT':
            m=M(s); lastsent[m]=t
            if lastfire and lastfire[0]==m: cast.append(t-lastfire[1])
        elif k=='EXP':
            m=M(s); g=re.search(r'sentAgo=(-?\d+)',s)
            if g and int(g.group(1))>0: rtt.append(int(g.group(1)))
            if m in cur: cur[m]['won']=1
        elif k=='HP':
            m=M(s); a,b=map(int,re.search(r'(\d+)->(\d+)',s).groups())
            if m in cur and b<a and cur[m]['other'] is None and not (m in lastsent and 0<t-lastsent[m]<400):
                cur[m]['other']=t-cur[m]['live']
        elif k=='DIE' and M(s) in cur:
            c=cur.pop(M(s)); c['life']=t-c['live']; out.append(c)
    life=[c['life'] for c in out]; oth=[c['other'] for c in out if c['other'] is not None]
    print(fn,'spawns',len(out),'won %.0f%%'%(100*sum(c['won'] for c in out)/max(1,len(out))))
    print('  life p10/25/50/75',[q(life,x) for x in (.1,.25,.5,.75)],' first-other p10/25/50',[q(oth,x) for x in (.1,.25,.5)])
    print('  react p25/50/75',[q(react,x) for x in (.25,.5,.75)],' cast p50',q(cast,.5),' rtt p50',q(rtt,.5))
    print('  share of spawns living longer than x ms:', ' '.join('%d:%.0f%%'%(x,100*sum(l>x for l in life)/max(1,len(life))) for x in (50,100,150,200,250,300,400,600,1000)))
