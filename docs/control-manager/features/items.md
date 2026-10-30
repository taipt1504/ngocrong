# Best-practice specs: items and inventory (F23–F27, F33, F41–F43, bag-full policy, option filters)

Paths are relative to `src/dragonboy252/java/nro/` unless stated. "HM" means `TaiptMod.java`.

Evidence tags:
- **[SRC]**: verified in this client.
- **[PRIV-N]**: private server NDLong1601/nro-server, commit `0fc368bf`:
  - `src/nro/models/shop/ShopService.java`: https://github.com/NDLong1601/nro-server/blob/0fc368bf8ebf08c920043e6c982519492779bc5d/src/nro/models/shop/ShopService.java
  - `src/nro/models/services_func/UseItem.java`: https://github.com/NDLong1601/nro-server/blob/0fc368bf8ebf08c920043e6c982519492779bc5d/src/nro/models/services_func/UseItem.java
- **[PRIV-A]** and **[PRIV-K]**: as defined in `docs/control-manager/research/tansat-tdlt-drops.md` and `docs/research/external.md`.
- **[COMM]**: community sources.
- **[GUESS]**: inference.

Private servers are not the official server. Their checks show what a server *can* enforce, not what the official one does.

## 0. Shared definitions

### 0.1 Mechanics levels used in every predicate

| Level | Meaning | Manager label |
|---|---|---|
| **M0: stock-automatic** | The stock client, or a game item, does this by itself. Examples: TDLT 521 auto-play eats beans and sends `requestPean` (`GameScr.java:4675-4685`). Stock auto-focus picks items in a ±48 px box while `auto != 0` (`Char.java:5250-5268`). Bùa Thu Hút 219 pulls your own drops to you (`items.tsv`, description). | Trong cơ chế game |
| **M1: stock-manual-equivalent** | The same packet sequence the stock UI sends, under the same client preconditions (item in bag, alive, NPC in range, shop open, server confirm awaited). Only the trigger is automated. Per `MODS.md` §2.9, "dùng item cần có item" counts as within mechanics. | Trong cơ chế game |
| **OUT** | A packet or sequence the stock client never sends, or that breaks a stock precondition. Examples: pick outside the 40 px box, sell without an open shop, no wait for the server confirm, teleport without TDLT, `pickItem(-1)`. | Ngoài cơ chế game (user's responsibility) |

Cadence is reported separately as a soft flag ("nhịp"). A human cannot open 30 capsules in 9 s. Cadence alone does not make a feature OUT, but the design always uses a human-plausible cadence.

### 0.2 Stock packets in this group [SRC]

| Action | Stock sequence | Evidence |
|---|---|---|
| Pick | Walk until `abs(dx) <= 40 && abs(dy) < 40`, then send one `ITEMMAP_MYPICK(-20) short itemMapId`. Template 673 asks for confirmation first. The reply is `-20` (id, msg, qty [+short for types 9/10/34]), or `-21`/`-19` when the item is gone. | `GameScr.java:432-465`, `Service.java:712`, `Controller.java:4398-4454` |
| Auto-focus pick | While `auto != 0`, `searchFocus` targets items in a ±48 px box (Chebyshev distance). When the bag is full it skips non-gold items (type != 9). `doFire` then calls `pickItem()`, which walks in with end-command 8002. | `Char.java:5250-5268`, `GameScr.java:4081-4082, 4430-4431, 1738` |
| Open NPC | Walk to `npc.cx ± (20..39)` while `abs(dx) >= 60`. When `abs(dx) < 60`: send `charMove` then `openMenu(npcTemplateId)`, with `tMenuDelay = 50` ticks. Menu choice: `confirmMenu(npcId, index)`. | `GameScr.java:4287-4320`, `:1765` |
| Sell | The sell button exists only inside the shop panel (`3002`): `Panel.java:2510-2511` (panel2 `position == 1`) and `:3406` (`typeShop == 0`). Sequence: `ITEM_SALE(7)` `saleItem(0, where 0 body / 1 bag, index)`. The server replies cmd 7 (`byte type, short id, UTF info`), which shows YES/NO (`Panel.saleRequest`, `:5608-5613`). YES (`3003`) sends `saleItem(1, type, id)` **using the echoed values**. | `Panel.java:5413-5428`, `Controller.java:4602-4606` |
| Drop | MOVEOUT `2003` sends `useItem(1, where, index, -1)`. The server replies `USE_ITEM(-43)` (`byte action, byte where, byte index, UTF info`), which opens `itemRequest` and a YES/NO dialog. YES (`2004`) sends `useItem(action == 0 ? 3 : 2, where, index, -1)`. The server then sends `ME_THROW(-18)`, which clears the slot. | `Panel.java:5375-5391, 4736-4746`, `Controller.java:3993-3998, 4477-4499` |
| Use item | Bag "Sử dụng" (`2001`) sends `useItem(0, 1, bagIndex, -1)`. By-template form `useItem(0, 1, -1, templateId)` is used by the stock bean code `useBeanFromBag`. Nothing is sent while `statusMe == 14`. | `Panel.java:5357-5373`, `Char.java:4637-4648`, `Service.java:875-889` |
| Item timer | `ITEM_TIME(-106)` carries `short iconId, short seconds`. If the icon already exists the timer is reset; otherwise it is added to `Char.vItemTime`. The list is cleared at login. `ItemTime.isExistItem(icon)` checks for it. | `Controller2.java:454-463`, `ItemTime.java:88-96`, `gameplay.md` §3.6 |
| Bag full | `GameScr.isBagFull()` returns true when no bag slot is null. | `GameScr.java:1226-1234` |

### 0.3 Server facts that shape the design

- **Pick.** No distance check. The owner must be you or -1 [PRIV-K, `external.md:230`]. Owner-only for 30 s, then public; despawn after 60 s [PRIV-A].
- **Sell.**
  - `sellItem` refuses with "Không thể thực hiện" when `idMark.getShopOpen() == null` [PRIV-N ShopService].
  - Items refused: item 570, any item with option 154, and items with an option-93 time limit.
  - The price is `template.gold / 4` (minimum 1). The server recomputes it at confirm time.
  - The confirm reply echoes `(where, index)`.
  - So the mod's shop-less sell is **rejected** on this server family.
- **Drop.** Refused on maps 21–23 and for item 570. Two steps with a server confirm [PRIV-N UseItem].
- **Buff items 381–385, 764.**
  - Re-use while active **resets the start timestamp**, so the remaining time is lost [PRIV-N `useItemTime`].
  - The 385 description says "+10 phút (tối đa 30 phút)", which implies stacking on the official server [GUESS, from the item text].
  - 381–384 descriptions say "tối đa 10 phút" (`items.tsv`).
- **Mystery capsule 380** (`openCSKB`) [PRIV-N]:
  - Needs a free bag slot ("Hàng trang đã đầy").
  - Rolls 4/9 gold (5–20k) or 5/9 one of 381–385. So F27 feeds F41.
- **Detector 379.** Sets `isUseMayDo`. A 380 drop needs Tương lai maps and icon 2758: 10 % [PRIV-A], 5 % [PRIV-K].
- **Porata 454/921** (`usePorata`) [PRIV-N]:
  - Using the earring **toggles** fusion: fused calls `unFusion()`, unfused calls `fusion(true)`.
  - The earring is not consumed.
  - It needs a pet, and `typeFusion != 4`.
- **Grapes 211/212.** Refused when stamina > 50 %. 211 restores to max; 212 adds +20 % [PRIV-N].
- **Rate limit.** No per-use cooldown in `useItem` [PRIV-N]. The official server is unknown.

### 0.4 Option guards (proposals 1.7 / 3.5)

`item_options.tsv` lines are id+2:
- 102 and 107 are both "# Sao Pha Lê" (`:104`, `:109`). 107 is the slot count and 102 the filled count [GUESS which is which].
- 72 is "Cấp #" (+N upgrade) (`:74`).
- 127–144 are set names and set bonuses (`:129-146`).
- 30 is "Không giao dịch" (`:32`).
- 93 is a time limit, and 154 is not sellable [PRIV-N].

**Defect [SRC]:** `Item.hasStarOption` checks only 107 (`Item.java:185-193`), not 102. `hasSetOption` checks 127–144 (`:163-172`). There is no check for 72.

**`ItemGuard.isProtected(item)`.** Use this predicate for every sell, drop or consume action. It returns true if any of the following holds:
- the item has option 102 or 107;
- it has option 72 with param ≥ 1;
- it has an option in 127–144;
- it has option 30 [conservative];
- it is equipped, or not in the bag;
- its type is in {0–5, 11, 23, 24, 32, 35} (gear) and its id is not explicitly whitelisted with "allow gear";
- it is a dragon ball (type 12), gold, gems or ruby (9/10/34), or a bean (type 6), unless explicitly listed.

This guard is hard-coded in the hook. The manager cannot turn it off.

## F23 + F24: Auto pick with pick / ignore lists

**1. Mechanics.** Stock pick is in §0.2:
- the 40 px box;
- one `-20` per item;
- walking, not teleporting;
- auto-focus box of ±48;
- skip non-gold when the bag is full.

Owner: the killer, then public after 30 s [PRIV-A]. The client is not told when an item turns public, so `ItemMap.playerId` stays stale [GUESS]. Bùa Thu Hút 219 makes the server pull your own drops (M0).

**2. Predicate.**
- **M0:** stock auto-focus is active (`GameScr.gI().auto != 0`), the item is within ±48, and it is picked through `GameScr.pickItem()`.
- **M1:** all of these hold:
  - `playerId ∈ {me, -1}`;
  - the character walked (or teleported only while TDLT icon 4387 is active, as in `TANSAT.md` §3);
  - it is inside `abs(dx) <= 40 && abs(dy) < 40` when it sends;
  - at most one `-20` is outstanding per item;
  - template 673 is skipped.
- **OUT:**
  - sending `-20` from outside the box ("remote pick");
  - teleport legs without TDLT (`HM.teleportTo` = 3× `charMove`, `HM:974-984`);
  - `pickItem(-1)` at home (`HM:921-923`); the stock client never sends it.

**3. Mod today [SRC].**
- `AutoPick.update` runs every 10 ticks (`HM:900`).
- It collects items within `autoPickDistance` (default 150, `HM:29`), owner me or -1, filtered by mode 0 (ignore list) or mode 1 (pick list with stack < 99) (`AutoPick.java:42-66`).
- Defects:
  - **It sends `pickItem` in the same call that starts the move** (`:88-98`). Most `-20`s are sent from outside the box, up to 50 per item (`:78`), about 20 s of spam.
  - The sort is descending and the code takes the last element, so it goes nearest first. That is correct but O(n²) (`:26-36`).
  - It does not stop for a full bag in mode 0. It keeps sending picks the server refuses.
  - `isPicking` is not cleared on disable unless the handler is used (`f23-f47.md` F23).
  - It returns to its start point with a teleport when `ts` is off (`:104-112`).
  - It is blocked by `AutoSellItems.isActive` (`HM:891`; proposals 0.4).
  - `isInSellList` does not trim, while the pick lists do (`Item.java:52-66, 91-105, 207-217`).
- The F24 lists persist in `Setup_PickItem` (`AutoPickSetupForm.java:88-110`). The defaults are `76;188;189;190` (pick) and `342;343;344;345` (ignore, satellites).

**4. Best-practice design: one `PickPlanner` shared by `anhat` and Tàn sát v2 (`TANSAT.md` §5.5).**

Candidate filter:
- `playerId == me || playerId == -1`;
- `pickAgeMs < 60 s`;
- template ≠ 673;
- the lists pass:
  - mode `all`: not in the ignore list;
  - mode `list`: in the pick list;
  - mode `value`: ground items carry no options (`ItemMap.java:10-31`), so value mode is template-based only: types 9/10/34, type 12, listed ids.
- Bag check:
  - free slot > 0; or
  - type ∈ {9, 10, 34}; or
  - [GUESS] stackable and the bag already holds a stack < 99 (verify on a test account; the `isUpToUp` dump is all False, which makes it unusable).

Movement:
- Plan by path cost, not straight-line distance.
- In standalone `anhat`, walk with `currentMovePoint` the same way stock does.
- Inside `farm`, only pick when already in the box, or when the item is near the route (`TANSAT.md` §5.5).

Send:
- Only when inside the box.
- One `-20`, then wait for `-20`, `-21` or `-19` with that id, for up to 1.5 s.
- Up to 3 tries, at least 700 ms apart. Then blacklist the item id for this map visit.

Parameters and defaults:

| Parameter | Default | Notes |
|---|---|---|
| `pickRadius` | 150 px | ≥ 40 |
| `mode` | all / list / value; default **all + ignore list** | |
| `tries` | 3 | |
| `maxDetourMs` | 1500 | inside `farm` |
| `returnHome` | off | Walk back, never teleport. Only when not farming. |
| `skipWhenCharm` | on | When Bùa Thu Hút is active, own drops come by themselves. Detection [GUESS]: charms are not in `vItemTime` (not verified). Fallback: a user toggle "có Bùa thu hút". |

Failure handling:
- Owner mismatch reply (msg non-empty, item stays): blacklist the item.
- Bag full: apply the bag-full policy (§BF).
- Item vanished: drop it from the queue.
- Captcha (`-85`) or PK suspension: pause.

Interactions:
- Picking never blocks attacking for more than 1 s.
- XMap and sell trips suspend picking.
- **Remove the dependency on `AutoSellItems.isActive`.**

Manager shows:
- per account: picks per hour by template (gold, 380, other);
- refused picks;
- the mechanics label: "Trong cơ chế" when every send in the last window was in the box; "Ngoài" if remote or teleport.

**5. Data / hook.**
- Get: `pick.on`, `pick.mode`, `pick.radius`, `pick.lists` (pick / ignore), `pick.stats` (count per template, refused, last reason), `pick.mech`.
- Set:
  - `pick.on`;
  - `pick.radius`. **Never** a bare `x`; with the legacy path use `x<N>`, or write the field and `Rms DistanceAutoPick`.
  - The lists: write the strings, then call `AutoPickSetupForm.save()`.
- Snapshot: `bagFree`, `bagSize`.
- The manager owns the lists per account; they move with the RMS sync in `MODS.md` §4.3.

**6. Value:** high. **Effort:** M. The planner is shared with `farm`; standalone mode is S once the planner exists.

## F25: Filter sell (town trip)

**1. Mechanics.**
- Selling needs an open typeShop-0 shop. The stock "Bán" tab is in the shop panel (§0.2), and the server requires `shopOpen` [PRIV-N].
- Home-village shop: NPC `cgender+7` (7 Bunma, 8 Dende, 9 Appule; `npcs.tsv`) in map `cgender*7` (0 Làng Aru, 7 Làng Mori, 14 Làng Kakarot; `maps.tsv`), as the mod uses (`AutoSellItems.java:35, 41`).
- The menu option that opens the shop comes from the server. Match the label "Cửa hàng" at runtime [GUESS: the label text; do not hard-code an index].
- Getting there: Xmap is walking plus waypoints, which is M1. Capsule 193/194 use is a stock item (`XMap.java:98-108`, stock `GameScr.java:2860-2890`).

**2. Predicate.**
- **M1:** all of these hold:
  - in the shop map;
  - `abs(cx - npc.cx) < 60`, reached by walking;
  - `openMenu` → `confirmMenu(shop option)` → `SHOP(-44)` received (`GameCanvas.panel.typeShop == 0`);
  - per item, `saleItem(0, 1, idx)` → cmd 7 received → `saleItem(1, echoedType, echoedId)`;
  - one item at a time.
- **OUT:**
  - no shop open;
  - teleport to the NPC without TDLT;
  - `saleItem(1)` sent before the cmd 7 reply;
  - a selling thread off the game thread.

**3. Mod today [SRC] (`AutoSellItems.java`).**
- Trigger precedence bug (`:31-32`).
- Teleport to the NPC (`:41-42`).
- A new `Thread` sends `saleItem(0)` and `saleItem(1, 1, i)` back to back, with **no shop open and no wait for cmd 7** (`:11-27`). It ignores the server's echoed type and id.
- Each stock confirm reply still opens a YES/NO dialog (`saleRequest`), so dialogs pile up [SRC logic].
- Guard: stars (107 only) and set; not 102 and not 72 (`:15`).
- The lock `isActive` is cleared only by GoBack (`GoBack.java:56-58`), which blocks everything else (`HM:891`; proposals 0.4).
- It runs every 40 ticks (`HM:913`).

**4. Best-practice design: `SellTrip` state machine on the game thread, in the hook.**

States: `IDLE → TRAVEL (Xmap to cgender*7) → APPROACH (walk to npc.cx ± 20..39) → OPEN (charMove + openMenu; wait for menu ≤ 5 s; confirmMenu(label "Cửa hàng"); wait for SHOP ≤ 5 s) → SELL loop → CLOSE (panel.hide) → RETURN (GoBack target) → IDLE.`

SELL loop:
- Pick the highest bag index that matches the sell list and passes `!ItemGuard.isProtected`. Higher index first means earlier indices stay valid.
- Send `saleItem(0, 1, idx)`.
- Wait for cmd 7 (≤ 3 s). Intercept it in the hook rather than showing the dialog; only when the trip is in SELL and `(type, id)` equals `(1, idx)`.
- Wait 400–900 ms at random (a human tapping YES).
- Send `saleItem(1, type, id)` with the echoed values.
- Wait for the bag update (`BAG -36` or `REFRESH_ITEM`), then 300–700 ms.
- If the slot is unchanged after 3 s, mark the template "unsellable" for this session.

Trigger, chosen by the user:
- bag full (`isBagFull`);
- free slots ≤ N;
- or manual "Bán ngay".

**No trip while** dead, a captcha is pending, in a dungeon, or the session limit is reached.

Guards (`MODS.md` §5.1):
- The user-entered id list is required; there is no default. This replaces the mod default `225`, Mảnh đá vụn (`FilterItemSetupForm.java:48-52`).
- `ItemGuard` always applies.
- Per-session cap on items sold (default 200) and trips (default 10).
- The confirm dialog in the manager lists the ids, resolved to names from `items.tsv`.
- Counters `spend.sell.items` and `spend.sell.gold` (the delta of `xu`).

Failure handling:
- NPC not found in the map: `need:npc`, abort to RETURN.
- Shop not opened, or the label is not found: `need:shop` (record the menu labels seen, to inspect).
- cmd 7 missing: skip the slot.
- "Không thể thực hiện" text: stop, `err:server refused`.
- Xmap fails: give up after 60 s.

Interactions:
- The trip owns movement. `farm`, pick and kok pause through **its own** `TripLock` flag, which is always cleared on exit and on disable.
- RETURN uses Goback's saved map and zone, but does not need `gb` to be on.
- TDLT refill and the sell trip are serialised by the same lock.

**5. Data / hook.**
- Get: `sell.on`, `sell.ids`, `sell.trigger`, `sell.freeSlots`, `sell.state`, `spend.sell.*`, `bagFree`.
- Set:
  - write the fields;
  - rewrite `Setup_FilterItem`: `byte action, UTF ids, byte trigger, int free` (`FilterItemSetupForm.java:79-82`);
  - update the stale TextFields (`f23-f47.md` §0).
- Commands: `sell.now`, `sell.abort` (clears the lock).
- The legacy `locdo` stays off on manager slots. The new trip replaces it.
- **Confirm interception.** The cmd 7 prompt arrives only at `Panel.saleRequest` (`Panel.java:5608`), which is outside `src/dragonboy252/manager/`. There are two options:
  - **(a) Patch (recommended).** Add one line at the top of `saleRequest`: `if (nro.ManagerHook.onSalePrompt(type, info, id)) return;`. The hook claims the prompt only when it matches its pending `(1, idx)`. A regen drops this patch, so re-apply it in the build step.
  - **(b) No patch.** After step 0, poll for the stock YES/NO dialog, call `GameCanvas.endDlg()`, then send `saleItem(1, 1, idx)`. This relies on the server echoing `(where, index)`, which is seen only in [PRIV-N].

**6. Value:** high (an unattended farm with a full bag stalls). **Effort:** M.

## F26: Filter drop

**1. Mechanics.** Drop is the stock MOVEOUT with a server confirm (§0.2). Refused on maps 21–23 and for item 570 [PRIV-N]. The dropped item lands on the ground; others may pick it [GUESS].

**2. Predicate.**
- **M1:** `useItem(1, 1, idx, -1)` → wait for `USE_ITEM(-43)` for **that** `(where, index)` → wait 400–900 ms → `useItem(action == 0 ? 3 : 2, where, index, -1)`. One item at a time. Not in maps 21–23.
- **OUT:**
  - a blanket auto-confirm of every server `USE_ITEM` prompt;
  - spam.

**3. Mod today [SRC].**
- `AutoDropFilteredItems` runs on AutoThread every 100 ms and scans the whole bag, sleeping 250 + 500 ms per slot (`AutoDropFilteredItems.java:6-14`). This stalls AutoThread (proposals 0.5).
- It runs continuously, with no bag-full trigger.
- `Panel.itemRequest` auto-confirms **any** server use/drop prompt while the filter is on (`Panel.java:4741-4743`). That includes prompts from manual actions and other server confirmations: an **unscoped confirm**.
- Guard: 107 and set only.

**4. Best-practice design.**
- Drop is a **bag-full fallback only**: for items in a separate `dropIds` list (default empty) that are not sellable, or when the sell trip is disabled.
- Run in the hook's per-tick queue: one item per step, waiting for the confirm.
- Confirm only a `(where, index)` the hook requested in the last 3 s. Otherwise show the stock dialog.
- `ItemGuard` always applies. Never drop in maps 21–23.
- Per-session cap (default 50).
- Manager confirm when it is enabled.

Manager shows: drops this session, by template.

**5. Data / hook.**
- Get: `drop.ids`, `spend.drop.*`.
- Set: the list.
- Legacy `filterItemAction = 1` is forced off on manager slots. Only this neutralises the unscoped auto-confirm at `Panel.java:4741-4743`.
- **Confirm interception.** Same choice as F25 §5, at `Panel.itemRequest` (`Panel.java:4736`):
  - (a) a one-line hook call that claims only the pending `(where, index)`; or
  - (b) poll for the dialog, call `endDlg`, then send `useItem(2/3, where, idx)`.

**6. Value:** low–medium. **Effort:** S (after the queue exists).

## BF: Bag-full policy (new, shared)

**1. Mechanics.** Stock behaviour with a full bag: auto-focus keeps gold and skips the rest (`Char.java:5259`). Nothing in stock sells or goes home by itself.

**2. Predicate.**
- Stop-pick is M0, because it mirrors stock.
- The sell trip is M1 when it uses §F25.
- Drop is M1 when it uses §F26.
- Going home (Xmap) is M1 when walking.

**3. Mod today.**
- Only F25 has a trigger (with bugs).
- F23 keeps sending refused picks.
- `TANSAT.md` §5.5 says "stop picking normal items and report".

**4. Design.** An ordered policy per profile, evaluated when `bagFree ≤ reserve` (default reserve 0; 1 if `cskb` is on, because capsules need a slot). Steps:
1. **Stop picking non-currency items.** Keep types 9/10/34, plus [GUESS] stack merges, plus the "priority" ids. Always on.
2. **Drop junk in place** (if `drop.ids` is set and the map is not 21–23).
3. **Sell trip** (if `sell.on`), then return.
4. **Go home and stop** the farm: Xmap to `cgender+21`, disable `farm`, `need:bag full`.
5. **Notify only.** This is the default when nothing else is configured.

Each action logs to the snapshot `bag.policy = <step>:<result>`.

**5. Data.** `bagFree`, `bagSize`, `bag.policy`, and the profile key `bagFull` (an ordered list).

**6. Value:** high. **Effort:** S, on top of F25/F26.

## OF: Option-based keep and sell filters (proposals 1.7 / 3.5)

**1. Mechanics.** Client-side reading only. Options arrive with bag items (`gameplay.md` §3.3).

**2. Predicate.** M0. It only filters decisions.

**3. Mod today.** Only 107 and 127–144 are checked (§0.4 defect). There is no type-based filter.

**4. Design.**
- `ItemGuard` (hard protection, §0.4).
- On top of it, a user "sell by rule" that is **opt-in per type**. Example: "sell gear type 0–4 with no 102/107/72 and level option below my gear" [GUESS: needs a test of server prices first].
- The bag panel overlay marks protected items: stars `n/max`, `+N`, set name.
- The manager shows protected counts.

**5. Data.** A snapshot of the bag summary: `[idx, tmpl, qty, protectedReason]`, on demand only, because it is large.

**6. Value:** medium. **Effort:** S (guard) / M (rules).

## F27: Open mystery capsule (`cskb`)

**1. Mechanics.**
- Using 380 from the bag is a stock "Sử dụng": `useItem(0, 1, idx, -1)`.
- The server needs a free slot and gives gold or one of 381–385 [PRIV-N].
- The user's group does **not** open capsules (`MODS.md` §8.2). The feature stays for other groups.

**2. Predicate.**
- **M1:** item 380 is in the bag, the character is alive, `bagFree ≥ 1`, one use outstanding at a time (wait for the bag update), and cadence ≥ 1 s.
- **OUT:** a burst every 300 ms while ignoring a full bag.

**3. Mod today [SRC].**
- AutoThread every ≥ 300 ms uses 380 until none is left, then turns itself off (`AutoThread.java:51-60`).
- It does not check free slots.
- It runs off the game thread.
- Its gated handler cannot turn it off (`HM:437-445`).

**4. Design.**
- Game-thread queue: use one capsule.
- Wait for the `BAG`/`REFRESH_ITEM` or the `-20`-like gold notification (≤ 3 s).
- Sleep 1.0–2.0 s at random.
- Repeat while `bagFree ≥ 1` and the count > `keep` (default 0).
- Optional `maxPerSession`.

Interaction:
- Results 381–385 feed F41 stock automatically.
- If `bagFree == 0`, pause with `need:bag`. This triggers BF only if the profile asks.

**5. Data / hook.**
- Get: `cskb.on`, the 380 count, `spend.cskb.opened`, gold gained, items gained.
- Set:
  - enable through the handler (it checks 380);
  - disable by writing `false` (`f23-f47.md` §0).

**6. Value:** medium. **Effort:** S.

## F41: Buff items (`acn` 381, `abh` 382, `abk` 383, `agx` 384, `aad` 385, `akt` 764, `amd` 379)

**1. Mechanics.**
- Use is the stock bag "Sử dụng".
- Effects are shown as `vItemTime` icons: 2754/2755/2756/2757/2760/7149/2758 (item `iconId`, `items.tsv`).
- Durations are up to 10 min for 381–384, and +10 min, max 30, for 385 (item text). 379 and 764 are unknown [GUESS ~10 min; read the `ITEM_TIME` seconds at runtime].
- Re-use while active **resets** the timer [PRIV-N]. So "use only after the icon is gone" is optimal on every server model.
- Máy dò 379: useful only in Tương lai maps. 380 drops at 10 % [PRIV-A] or 5 % [PRIV-K] per kill while 2758 is active.
  - Tương lai map ids: `isMapTL` = 92, 93, 94, 96, 97, 98, 99, 100 [PRIV-A `src/real/map/Zone.java`, https://github.com/duanngohuu/NRO]. The 380 roll needs `ExitsItemTiem(2758) && zone.isMapTL()` [PRIV-A `Mob.java`]. Names: `maps.tsv` (Thành phố phía đông/nam/bắc, Đảo Balê, Cao nguyên, Ngọn núi/Thung lũng phía bắc, Thị trấn Ginder). The official set may differ.

**2. Predicate.**
- **M1:** all of these hold:
  - the item is in the bag;
  - `statusMe != 14` (`Service.useItem` guard);
  - the icon is absent;
  - one use outstanding.
- For 379, add "in a Tương lai map" as a **usefulness** gate, not a mechanics gate.
- **OUT:** none in the design. The only soft flag is a fixed cadence across accounts, which the random 0–3 s removes.

**3. Mod today [SRC].**
- Every 100 ticks, if the icon is absent it uses the item (`AutoUseBuffItems.java:41-88`).
- The cadence depends on game speed (`td`).
- There is no buffer.
- It can double-use before `ITEM_TIME` arrives.
- No map gate for 379. The user's farm map may not be Tương lai, which burns 379.
- The gated handler cannot turn it off (`HM:374-436`).
- It runs regardless of the `HM:891` gate and while travelling.

**4. Design: `BuffScheduler` as in `MODS.md` §4.4, plus these items.**
- `buffer` defaults to 5 s, plus a fixed random 0–3 s, per item.
- Wait up to 15 s for the icon. Three misses give `need:server không nhận`.
- Space uses at least 1.5 s apart.
- Re-check after `need:item` every 10 s.
- **Context gates**, per item, default on:
  - not dead;
  - not during a map load or Xmap;
  - not in home maps 21–23;
  - for 379, only in a Tương lai map (`isMapTL` set above), **and only while `farm`/pick is running**;
  - for 381/384, only while farming or when a boss is in focus [optional].
- **385 Ẩn danh:** expiry-based like the others. Do not try to stack, because the server behaviour conflicts (§0.3).
- Prefer `useItem(0, 1, idx, -1)` (the stock bag path) over the template form.
- Counters per item: uses this session and `spend.<key>`. Optional `maxPerSession`.
- Login: `vItemTime` is cleared and then re-sent by the server [SRC `Controller.java:1251`]. Wait 5 s after `IN_GAME` before judging "absent".

Manager shows: per account and item, `active m:ss` / `wait s` / `need:item 379` / `need:map` (for 379 outside Tương lai), and the stock count.

**5. Data / hook.**
- Snapshot: `buff.<key>`, item counts (379, 380, 381–385, 764), `mapId`, and the map's `isTL`.
- Set:
  - write the legacy flags `false` (they must stay off; the scheduler replaces them);
  - per-item scheduler config.

**6. Value:** high (the user's 379 use). **Effort:** M (the scheduler is already specified; add the gates).

## F42: Custom item list (`templateId-iconId;…`)

**1. Mechanics.** The same as F41 for any timed item, provided that its icon equals the effect icon. That holds for 379/381–385/764 (`iconId` equals the effect icon) [SRC data]. Other items are unknown.

**2. Predicate.** M1 as F41, plus `template.type ∈ {27, 29}` (usable consumables) and not `ItemGuard`. Items with no timer icon can never become "active", so they would be consumed every cycle. That is OUT in effect (a drain), so block it.

**3. Mod today [SRC].**
- Every 100 ticks (`AutoUseBuffItems.java:97-118`).
- One `try` around the whole list: a malformed entry aborts the rest.
- No validation that the icon ever appears, so an infinite drain is possible.
- RMS `ItemConfig`.

**4. Design.**
- Fold the list into `BuffScheduler` as generic entries `{tmpl, icon, buffer}`.
- Validate on save: integers, tmpl present in `items.tsv`, icon is the template's `iconId` or a user override.
- Runtime: three misses (no icon after use) disables the entry with `need:no timer`.
- Per-entry session cap (default 10).

**5. Data / hook.**
- Set `buff.custom` = list.
- Write `AutoUseBuffItems.itemConfigList = ""` (keep the legacy path off).

**6. Value:** medium. **Effort:** S.

## F43: Grapes (`anho`)

**1. Mechanics.**
- Grapes 211 (100 %) and 212 (+20 %) restore stamina.
- The server refuses above 50 % stamina [PRIV-N].
- Use by template, as the stock bean code does.
- Stock auto-play does **not** eat grapes. Only beans (`GameScr.java:4652-4788`).

**2. Predicate.**
- **M1:** stamina ≤ threshold (≤ 50 %), the item is in the bag, alive, one use per 3 s.
- **OUT:** none.

**3. Mod today [SRC].**
- Stamina ≤ 10 %: use the first 211 or 212 found, 1 s delay (`AutoUseBuffItems.java:126-139`).
- No preference: it may spend 211 (full) when 212 would do.
- Uses the client `cStamina`. The server value arrives through `-68`, which is fine.

**4. Design.**
- Threshold default 10 %.
- Prefer 212 when `need ≤ 20 %` would suffice, else 211. Simple rule: at ≤ 10 % use 211 if present, else 212; then re-check after the `-68` update.
- Pause when stamina reads 0 and no grapes are left: `need:item 211/212`. Tàn sát v2 stops attacking.
- Count `spend.anho`.

**5. Data.** `stamina%`, grape counts. Set `anho.on` and the threshold.

**6. Value:** medium. **Effort:** S.

## F33: Porata / earring fusion (`abt`)

**1. Mechanics.**
- Using 454/921 is stock "Sử dụng". The server **toggles** fusion: not fused → fuse, fused → un-fuse. The earring is not consumed. It needs a pet [PRIV-N `usePorata`].
- Fusion broadcast: `Cmd.FUSION` `byte type, int charId` → `Char.setFusion` (`Controller2.java:1020-1031`).
- `isFusion` is only the **animation** flag, cleared after `tFusion ≥ 100` (`GameScr.java:1015-1016`).
- The persistent fused flag is `isNhapThe`. It is set in `setFusion` (type 1 → false, else true; `Char.java:2116-2121`) and loaded at login (`Controller.java:1411`) [SRC; the meaning "fused" is GUESS-strong].

**2. Predicate.**
- **M1:** to fuse, all of these hold:
  - `!isNhapThe`;
  - `havePet`;
  - an earring is in the bag;
  - alive;
  - at least 10 s since the last fusion event.
- To un-fuse: only on an explicit user mode.
- **OUT:** none in the design. The mod's periodic re-use is mechanically "allowed" but **counter-productive** (it un-fuses).

**3. Mod today [SRC].**
- Mode 0 uses the earring when HP or MP ≤ % (`AutoUseBuffItems.java:141-157`). If already fused, this **un-fuses** at low HP.
- Mode 1 uses it every `porataDelay` (default 15 s, `:158-167`), so it flips fusion every 15 s.
- Neither checks the fused state.
- It also forces the pet status every 10 ticks (`HM:949-971`), which fights `kok`.

**4. Design.**
- Mode "keep fused" (default): if `!isNhapThe && havePet`, use the earring. After use, wait ≤ 5 s for `FUSION`. Three misses give `need:server`.
- Mode "fuse at low HP" (fuse only, never un-fuse).
- Pet-status enforcement: send `petStatus` only on change after an un-fuse event, not every 10 ticks.
- Mutually exclusive with `kok` in the catalog.

Manager shows: fused yes/no, the pet present.

**5. Data / hook.**
- Get: `porata.on`, `isNhapThe`, `havePet`, the earring id.
- Set: mode and pet status. Write the legacy `isAutoPorata = false`.

**6. Value:** medium. **Effort:** S.

## Summary

| key | feature | within-mechanics predicate | best-practice summary | effort |
|---|---|---|---|---|
| `anhat` / `pick.*` | F23 auto pick + F24 lists | owner ∈ {me, -1}; walk (teleport only with TDLT 4387); send one `-20` only inside `abs(dx) <= 40 && abs(dy) < 40`; skip 673. OUT: remote `-20`, `pickItem(-1)` at home | shared `PickPlanner` with `farm`; wait for reply; 3 tries; bag-aware; blacklist refused; never bare `x`; stats per template | M |
| `sell.*` | F25 filter sell | in `cgender*7`, `abs(dx) < 60` to NPC `cgender+7`, shop opened via menu (`SHOP -44`), `saleItem(0)` → await cmd 7 → `saleItem(1, echoed)`. OUT: no shop, no confirm wait, teleport | `SellTrip` state machine on the game thread; label-matched shop option; one item at a time, 0.4–0.9 s confirm delay; `ItemGuard`; user list only; session caps; own lock, return through Goback target | M |
| `drop.*` | F26 filter drop | `useItem(1)` → await `USE_ITEM` for that slot → `useItem(2/3)`; not maps 21–23. OUT: blanket auto-confirm, AutoThread sleeps | bag-full fallback only; scoped confirm; queue one per step; `ItemGuard`; cap 50 | S |
| `bagFull` | Bag-full policy | stop-pick mirrors stock (M0); others inherit F25/F26 | ordered: stop non-currency picks → drop junk → sell trip → home + stop → notify (default) | S |
| `guard` / rules | Option filters | read-only (M0) | hard guard: 102/107, 72 ≥ 1, 127–144, 30, gear/DB/beans/currency unless whitelisted; fixes the `hasStarOption` 102 gap; opt-in type rules | S / M |
| `cskb` | F27 open capsule 380 | 380 in bag, alive, `bagFree ≥ 1`, one outstanding, ≥ 1 s. OUT: 300 ms burst ignoring a full bag | game-thread queue, wait for the bag update, 1–2 s random, keep-N, pause on full bag | S |
| `acn abh abk agx aad akt amd` | F41 buff items | item in bag, alive, icon absent, one outstanding; 379 useful only in Tương lai maps while farming | `BuffScheduler` (`MODS.md` §4.4): expiry + 5 s + random 0–3 s, 15 s icon wait, 1.5 s spacing; context gates (map, farming, not loading); never re-use while active (timer reset) | M |
| `buff.custom` | F42 custom list | as F41, and the item must produce a timer icon | fold into `BuffScheduler`; validate tmpl/icon; three misses disables; per-entry cap | S |
| `anho` | F43 grapes | stamina ≤ threshold (≤ 50 %), item present, alive | threshold 10 %, 211/212 preference, wait for `-68`, `need:item` | S |
| `porata` | F33 earring fusion | `!isNhapThe && havePet`, earring present, alive, ≥ 10 s since the last fusion | "keep fused" mode; never periodic re-use (it toggles un-fuse); `petStatus` only on change; exclusive with `kok` | S |

Open checks (test account, read-only capture):
1. The official shop menu label and index for Bunma/Dende/Appule.
2. Whether a full bag accepts stack merges on pick.
3. 379 and 764 durations (read `ITEM_TIME` seconds).
4. Whether Bùa Thu Hút appears in `vItemTime`.
5. Whether `isNhapThe` tracks Porata fusion.
