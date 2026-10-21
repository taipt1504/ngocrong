# Translate rename proposals written against the generated sources back into mapping entries keyed on the
# deobfuscated (pre-mapping) names, so they can be appended to mappings/*.tsv.
#
#   python3 translate_names.py <out.jar.names.tsv> <proposals.tsv>... > new-entries.tsv
#
# proposals.tsv lines (current names as they appear in src/*/java):
#   c  <CurrentClassSimpleName>  <NewName>
#   f  <CurrentClassSimpleName>  <currentField>   <newName>
#   m  <CurrentClassSimpleName>  <currentMethod>  <newName>  [<descriptor>]   (descriptor disambiguates overloads)
import re, sys

IDENT = re.compile(r'^[A-Za-z_$][A-Za-z0-9_$]*$')
names = [l.rstrip('\n').split('\t') for l in open(sys.argv[1]) if l.strip()]
cls_final = {}            # obf internal -> final simple name
by_final_cls = {}         # final simple name -> [obf internal]
for t in names:
    if t[0] == 'c':
        cls_final[t[1]] = t[2]
        by_final_cls.setdefault(t[2], []).append(t[1])
fields, methods = {}, {}
for t in names:
    if t[0] == 'f':
        fields.setdefault((cls_final[t[1]], t[4]), []).append(t)
    elif t[0] == 'm':
        methods.setdefault((cls_final[t[1]], t[4]), []).append(t)

out, bad = [], 0
for p in sys.argv[2:]:
    for n, line in enumerate(open(p), 1):
        t = line.rstrip('\n').split('\t')
        if not line.strip() or line.startswith('#'):
            continue
        new = (t[3] if t[0] == 'm' and len(t) == 5 else t[-1]).strip()
        if not IDENT.match(new):
            print(f'{p}:{n}: invalid name {new!r}', file=sys.stderr); bad += 1; continue
        if t[0] == 'c' and len(t) == 3 and len(by_final_cls.get(t[1], [])) == 1:
            out.append(f'c\t{by_final_cls[t[1]][0]}\t{new}')
        elif t[0] == 'm' and len(t) == 5 and (t[1], t[2]) in methods:
            hit = [k for k in methods[(t[1], t[2])] if k[3] == t[4].strip()]
            if len(hit) != 1:
                print(f'{p}:{n}: not found {line.strip()!r}', file=sys.stderr); bad += 1; continue
            k = hit[0]
            out.append(f'm\t{k[1]}\t{k[2]}\t{k[3]}\t{new}')
        elif t[0] in 'fm' and len(t) == 4 and (t[1], t[2]) in (fields if t[0] == 'f' else methods):
            hit = (fields if t[0] == 'f' else methods)[(t[1], t[2])]
            if len(hit) != 1:
                print(f'{p}:{n}: ambiguous {t[1]}.{t[2]}', file=sys.stderr); bad += 1; continue
            k = hit[0]
            out.append(f'{t[0]}\t{k[1]}\t{k[2]}\t{k[3]}\t{new}')
        else:
            print(f'{p}:{n}: not found {line.strip()!r}', file=sys.stderr); bad += 1
print('\n'.join(out))
print(f'translated {len(out)}, rejected {bad}', file=sys.stderr)
