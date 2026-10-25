import sys,re,collections
# outcome of each FIRE by mob age at fire and mob HP state
R=collections.defaultdict(lambda:[0,0]);iv=[];tl=[]
for fn in sys.argv[1:]:
    live={};fires=[];last=None;exp=[]
    for l in open(fn,errors='replace'):
        if not l.startswith('[ftrace] '): continue
        p=l.split();t=int(p[1]);k=p[2]
        m=re.search(r'mob=(-?\d+)',l);m=int(m.group(1)) if m else None
        if k=='LIVE': live[m]=t
        elif k=='DIE': live.pop(m,None)
        elif k=='FIRE':
            h=re.search(r'hp=(\d+)/(\d+)',l)
            if not h: continue
            cur,mx=int(h.group(1)),int(h.group(2))
            fires.append([t,m,t-live.get(m,t),cur*100//max(1,mx),0])
            if last: iv.append(t-last)
            last=t
        elif k=='EXP':
            for f in reversed(fires[-6:]):
                if f[1]==m and 0<=t-f[0]<=600 and not f[4]: f[4]=1;break
    for t,m,age,hp,w in fires:
        a='age<50' if age<50 else 'age<150' if age<150 else 'age<400' if age<400 else 'age>=400'
        h='full' if hp>=100 else 'hit' if hp>0 else 'dead'
        R[(h,a)][0]+=1;R[(h,a)][1]+=w
iv.sort()
print('fire interval ms p10/50/90',iv[len(iv)//10],iv[len(iv)//2],iv[len(iv)*9//10], 'n',len(iv))
for k in sorted(R): n,w=R[k];print(k,'fires',n,'landed',w,'%d%%'%(100*w//max(1,n)))
