# nro-mod

Rebuildable Java sources for `docs/source/Dragonboy250 v3.5.jar` (J2ME game) and `docs/source/HERO-Emulator-V2.jar`
(MicroEmulator 2.0.4 + HERO additions), recovered by decompilation.

## Layout

| Path | Content |
|---|---|
| `src/dragonboy252/java` | game sources, packages `nro.*` (MIDlet `nro.TaiptMidlet`; layout in `docs/MODDING.md`) |
| `src/dragonboy252/resources` | game images/data + original `META-INF/MANIFEST.MF` |
| `src/taipt-emulator/java` | emulator sources (`org.microemu.*`, `javax.microedition.*`; embedded ASM in `org.microemu.asm`) |
| `src/taipt-emulator/resources` | emulator device skins + manifest (`Main-Class: org.microemu.app.Main`) |
| `src/taipt-emulator/stubs` | compile-only stub of `netscape.javascript.JSObject` (not packaged) |
| `lib/` | MIDP 2.0 / CLDC 1.1 API stubs (org.microemu 2.0.4) the game compiles against |
| `mappings/` | name mappings (source of truth for class/field/method names) |
| `tools/decompile/` | scripts that regenerate `src/*/java` from the original jars |
| `decompiled/` | first raw jadx output, kept for reference only |

Gradle projects: `:emulator` = `src/taipt-emulator`, `:game` = `src/dragonboy252`, `:manager` = `src/manager`
(Control Manager, written by hand, see `docs/control-manager/`).

## Build, run, debug

Release for players: `./gradlew releaseZip` -> `build/release/nro-mod-<version>.zip` (jars, launchers and the
Vietnamese install and user guide `docs/release/HUONG-DAN.md`).

Needs JDK 17+ (sources compile with `--release 8`, full debug info).

```bash
./gradlew build                          # build/libs/emulator.jar, build/libs/game.jar
./gradlew run                            # emulator from source, loading the game built from source
./gradlew run -PgameJar=/abs/path.jar    # emulator from source with another MIDlet jar
./gradlew run --debug-jvm                # same, waits for a debugger on localhost:5005
java -jar build/libs/emulator.jar build/libs/game.jar   # packaged jars
./gradlew runManager                     # emulator + Control Manager (account manager, multi-slot login)
java -jar build/libs/manager.jar build/libs/game.jar    # same, packaged jars
```

- IntelliJ IDEA: open the folder as a Gradle project; run or debug the shared configuration **Run emulator + game**.
  Breakpoints work in both emulator and game sources (the game is loaded by the emulator's MIDlet class loader).
- VS Code: `./gradlew run --debug-jvm`, then start **Attach to emulator** (`.vscode/launch.json`).
- After changing game code, restart the run: the emulator instruments game classes when it loads them, so hot swap
  of game classes is not reliable. Emulator classes hot swap normally.

Game classes are rewritten after compilation to class version 49 without stack map frames (`src/dragonboy252/build.gradle`),
because the emulator instruments MIDlets with an old ASM that drops frames. The rebuilt game targets desktop-JVM
emulators only: it uses `StringBuilder` and is not preverified, so it will not run on real CLDC phones even though the
manifest still says CLDC-1.1 / MIDP-2.1.

Running the game connects only to the game server (`112.213.94.23:14445` or the server picked in `ServerListScreen`),
through the slot's proxy when one is set. The original mod's notice URL (`hunghero.id.vn`) and Firebase remote control are
removed (`docs/security/AUDIT.md` G1, G2); web links open only after a confirmation.

## How the sources were recovered

- Emulator jar is only a loader: `data.bin` is AES/CBC encrypted with the key in `loader.Bootstrap`; the
  decrypted jar is the real emulator. The rebuilt emulator ships unencrypted, without the loader.
- `tools/decompile/Deobf.java` (ASM) removes the obfuscation before decompiling: constant tables, `x ^ k ^ k`,
  opaque predicates, XOR strings (game, key `hunghero`), per-class `mS()` strings (emulator), shuffled field order,
  bogus synthetic flags.
- `tools/decompile/MapApply.java` applies the names in `mappings/game.tsv` / `mappings/emulator.tsv` (keyed on the
  original obfuscated names; overrides renamed as a family, library overrides never renamed). Identifiers without a
  name become `class_N` / `field_N` / `method_N`. Then Vineflower 1.12.0 decompiles.
- The mappings were bootstrapped by `tools/decompile/Matcher.java` (bytecode matching against community NRO 2.3.0 /
  2.3.7 clients and upstream MicroEmulator 2.0.4) and completed by AI-generated name proposals (not all verified)
  (`translate_names.py` + `merge_mapping.py`). Game names were then aligned with the named C# NRO client
  (`csalign.py`: method bodies compared reference by reference; C# names win where the vote is clear), emulator names
  with upstream MicroEmulator (`Matcher.java` unique-signature pass).
- Parameter names (`p` lines in the mappings) come from the C# client (game) and upstream debug info
  (`upstream_params.py`, emulator); MapApply emits them as a local variable table.
- `cmd_constants.py` writes `nro/net/Cmd.java` from `mappings/cmd.tsv` and replaces command ids with `Cmd.NAME`:
  main ids in `new Message((byte)N)` and switches over `<msg>.command`, sub-command ids in
  `messageNotLogin/messageNotMap/messageSubCommand((byte)N)` and the matching handler switches in `Controller`.
- Local variables are named by Vineflower's `--variable-renaming=jad`; `fixdupvars.py` fixes the few duplicate
  names it produces and `name_leftovers.py` names parameters still called `varN`. Compiled with `-g:none`, the result
  was checked to give the same bytecode as the build without variable renaming (only slot numbers and captured
  `val$` names differ). Where things live: `docs/MODDING.md`.
- `fixups_*.py` patch the few spots that are not valid Java; `addthrows.py` restores stripped `throws`;
  `autocast.py` adds casts lost with stripped generics.
- `widen_locals.py` turns `byte`/`short` locals the decompiler invented back into `int` (a `byte` loop counter wraps
  at 127 and hangs the game), in every method that compiles to more `i2b`/`i2s` than in `mapped.jar`.

- `MapApply` also moves classes: a class value with a package (`c nro/Z nro/model/NpcTemplate`) puts the class there.
  The game's flat `nro` package and the emulator's flat `emu` package (inner classes the obfuscator had pulled out)
  are split this way.
- Hand edits to the generated sources (the security fixes in `docs/security/AUDIT.md`, the TaiPT.DEV labels) are kept
  in `tools/decompile/patches/*.patch`; regen applies them last. After changing generated code by hand, commit, then
  run `tools/decompile/save_patches.sh` and commit the patches.

Regenerate after editing a mapping. This rewrites `src/*/java`; with the patches applied the result equals the
committed sources (`git status` stays clean):

```bash
WORK=/tmp/db-work    tools/decompile/regen_dragonboy.sh
WORK=/tmp/emu-work   tools/decompile/regen_emulator.sh
```
