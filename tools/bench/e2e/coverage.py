#!/usr/bin/env python3
"""Coverage of the mod cards (docs/control-manager/workflow.md 2): unit, integration and E2E per card.

    python3 -I tools/bench/e2e/coverage.py            prints the table (Markdown)
    python3 -I tools/bench/e2e/coverage.py --write    also writes docs/control-manager/coverage.md

Cards come from ModCatalog (new Component("id", ...)); unit tests from UNIT (each must exist); integration is
CatalogIntegrationTest for every card plus INTEGRATION; E2E is the latest result of a scenario whose #card names the
card in build/e2e/results.tsv. A card is covered when all three are there and its latest E2E passed.
"""
import os
import re
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..', '..', '..'))
HOOK_T = 'src/dragonboy252/manager-test/nro/'
MGR_T = 'src/manager/test/dev/taipt/manager/'
# Cards whose E2E the user put on hold (2026-11-08): shown as such, still counted as not covered.
ON_HOLD = {
    'bossskill': 'treo (người dùng 2026-11-08): chưa gặp boss trong 5 lượt',
    'stashfull': 'treo (người dùng 2026-11-08): tài khoản test không có đồ sao/+N/set',
    'bossauto': 'treo (người dùng 2026-11-08): nhân vật test yếu, hết giờ trên đường tới boss',
}
UNIT = {
    'farm': [HOOK_T + 'hook/farm/FarmPlannerTest.java', HOOK_T + 'hook/combat/CombatCoreTest.java'],
    'farmhp': [HOOK_T + 'hook/farm/FarmPlannerTest.java'],
    'autohit': [HOOK_T + 'hook/combat/TargetKeeperTest.java'],
    'farmhop': [HOOK_T + 'hook/farm/ZoneHopTest.java'],
    'farmmobs': [HOOK_T + 'hook/farm/FarmCardsTest.java'],
    'farmsuper': [HOOK_T + 'hook/farm/FarmCardsTest.java'],
    'dbq': [HOOK_T + 'mod/MobFreezeTest.java'],
    'hoisinh': [HOOK_T + 'hook/core/DeadHomeTest.java'],
    'goback': [HOOK_T + 'hook/core/GoBackTaskTest.java'],
    'farmskill': [HOOK_T + 'hook/combat/SkillPickTest.java', HOOK_T + 'hook/farm/StockAutoSkillTest.java'],
    'skilllock': [HOOK_T + 'hook/combat/SkillPickTest.java'],
    'autoskill': [HOOK_T + 'hook/combat/SkillKeeperTest.java'],
    'mapgoal': [MGR_T + 'slot/SlotControllerTest.java'],
    'mapvehicle': [HOOK_T + 'hook/item/CapsulePaceTest.java', HOOK_T + 'hook/core/MapRouteTest.java'],
    'speed': [HOOK_T + 'hook/control/RunSpeedTest.java'],
    'bossauto': [HOOK_T + 'hook/combat/BossAttackTest.java'],
    'bossscan': [MGR_T + 'slot/SlotControllerTest.java'],
    'bosshunt': [HOOK_T + 'hook/farm/BossHuntTest.java'],
    'bossskill': [HOOK_T + 'hook/combat/SkillKeeperTest.java'],
    'pick': [HOOK_T + 'hook/core/PickCoreTest.java'],
    'nopick': [HOOK_T + 'hook/core/PickCoreTest.java'],
    'drop': [HOOK_T + 'hook/item/DropQueueTest.java'],
    'stashfull': [HOOK_T + 'hook/item/StashFullTest.java', HOOK_T + 'hook/core/GoBackTaskTest.java'],
    'bean': [HOOK_T + 'hook/supply/BeanKeeperTest.java', HOOK_T + 'hook/supply/HomeHealTest.java'],
    'light': [HOOK_T + 'mod/auto/HideObjectsTest.java', HOOK_T + 'hook/ui/LoginMaskTest.java'],
    'background': [HOOK_T + 'hook/control/ModOptionsTest.java'],
    'views': [HOOK_T + 'hook/ui/HudTest.java'],
    'bossnotice': [HOOK_T + 'hook/control/BossNoticeTest.java'],
    'items': [HOOK_T + 'hook/item/BuffTimerTest.java'],
    'tdlt': [HOOK_T + 'hook/supply/TdltKeeperTest.java'],
    'petcall': [HOOK_T + 'hook/pet/PetCallTest.java'],
    'antiidle': [HOOK_T + 'hook/pet/PetCardsTest.java'],
    'kaioken': [HOOK_T + 'mod/auto/AutoKaiokenTest.java'],
    'flag': [HOOK_T + 'hook/pet/FlagTest.java'],
    'petx2': [HOOK_T + 'hook/pet/PetCardsTest.java'],
    'petunfuse': [HOOK_T + 'hook/pet/PetCardsTest.java'],
    'petfuse': [HOOK_T + 'hook/pet/PetFuseTest.java', HOOK_T + 'hook/pet/PetInfoSourceTest.java'],
    'petmode': [HOOK_T + 'hook/pet/PetModeResetTest.java'],
    'autologin': [MGR_T + 'slot/AutoLoginTest.java'],
    'chat': [HOOK_T + 'mod/auto/AutoChatTest.java'],
    'pickhist': [MGR_T + 'store/PickHistoryTest.java'],
    'evhunt': [HOOK_T + 'hook/farm/EventHunterTest.java'],
    'evboss': [HOOK_T + 'hook/farm/EventHunterTest.java'],
    'modskin': [HOOK_T + 'hook/ui/ModSkinTest.java', HOOK_T + 'mod/auto/CustomBackgroundTest.java'],
    'zonelist': [HOOK_T + 'hook/ui/StripTapTest.java'],
    'quickitems': [HOOK_T + 'hook/item/QuickItemsTest.java', HOOK_T + 'hook/ui/ItemMenuTest.java'],
    'autopoint': [HOOK_T + 'hook/supply/PointPlanTest.java'],
    'namekbuff': [HOOK_T + 'hook/combat/NamekBuffTest.java'],
    'fusemodes': [HOOK_T + 'hook/pet/FuseModesTest.java'],
    'autoclose': [HOOK_T + 'hook/control/AutoCloseTest.java'],
}


def cards():
    src = open(os.path.join(ROOT, 'src/manager/java/dev/taipt/manager/mod/ModCatalog.java'), encoding='utf-8').read()
    return re.findall(r'new Component\("([^"]+)", "([^"]+)", "([^"]+)"', src)


def scenarios():
    d = os.path.join(ROOT, 'tools/bench/e2e/scenarios')
    out = {}
    for f in sorted(os.listdir(d)):
        for line in open(os.path.join(d, f), encoding='utf-8'):
            if line.startswith('#card '):
                for c in line[6:].split():
                    out.setdefault(c, []).append(f)
    return out


def results():
    p = os.path.join(ROOT, 'build/e2e/results.tsv')
    last = {}
    if os.path.exists(p):
        for line in open(p, encoding='utf-8'):
            cols = line.rstrip('\n').split('\t')
            if len(cols) >= 4 and cols[3] != 'INCONCLUSIVE':  # a run that never got in says nothing of the card
                for c in cols[1].split():
                    last[c] = (cols[0], cols[3])
    return last


def main(argv):
    sc, res = scenarios(), results()
    rows, covered = [], 0
    for cid, group, title in cards():
        unit = [u for u in UNIT.get(cid, []) if os.path.exists(os.path.join(ROOT, u))]
        e2e = res.get(cid)
        ok = bool(unit) and e2e is not None and e2e[1] == 'PASS'
        covered += ok
        rows.append('| %s | %s | %s | %s | %s | %s | %s |' % (
            group, title, cid, ', '.join(os.path.basename(u)[:-5] for u in unit) or '**thiếu**',
            'CatalogIntegrationTest', ('%s %s' % (e2e[1], e2e[0])) if e2e else ('**chưa chạy**' if cid in sc else '**chưa có kịch bản**'),
            'đủ' if ok else ('**' + ON_HOLD[cid] + '**' if cid in ON_HOLD else '**chưa**')))
    total = len(rows)
    head = ['# Độ phủ test theo thẻ', '',
            'Sinh bởi `python3 -I tools/bench/e2e/coverage.py --write` (workflow.md mục 2). Phủ: %d/%d thẻ (%.1f %%).'
            % (covered, total, 100.0 * covered / total), '',
            '| Nhóm | Thẻ | id | Unit | Integration | E2E gần nhất | Phủ |', '|---|---|---|---|---|---|---|']
    text = '\n'.join(head + rows) + '\n'
    print(text)
    if '--write' in argv:
        open(os.path.join(ROOT, 'docs/control-manager/coverage.md'), 'w', encoding='utf-8').write(text)


if __name__ == '__main__':
    main(sys.argv[1:])
