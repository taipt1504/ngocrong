package dev.taipt.manager.store;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import javax.imageio.ImageIO;

import dev.taipt.manager.ManagerLog;

/**
 * Item icons without a game in play: what the games of this machine saved over time, and what the game jar carries.
 * - Every icon a game received is saved in its RMS as record store "vj1Small&lt;id&gt;" (zoom 1); the server only answers
 *   about a hundred icon requests per login, so they add up over logins. They are copied into the manager's cache.
 * - The jar's atlases Big0..Big3 (XOR-encoded PNG) hold the oldest icons; the table of where each one is (record store
 *   "vjNR_image", from the game's data) cuts them out.
 * Read only, no network. Runs once at start on its own thread.
 */
public final class IconHarvest {
    private static final Pattern SMALL = Pattern.compile("vj1Small(\\d+)\\.rs");
    private static final byte[] XOR = {-22, 2, 12, 4, 5, 2, -10};

    private IconHarvest() {
    }

    public static void start(Path emulatorDir, String gameJar) {
        Thread t = new Thread(() -> {
            int saved = 0;
            int cut = 0;
            try {
                saved = fromRms(emulatorDir);
                cut = fromAtlases(emulatorDir, gameJar);
            } catch (RuntimeException e) {
                ManagerLog.warn("không đọc được icon đã lưu: " + e);
            }
            if (saved + cut > 0) ManagerLog.info("Icon item: " + saved + " từ dữ liệu game đã lưu, " + cut + " từ file game.");
        }, "icon-harvest");
        t.setDaemon(true);
        t.start();
    }

    private static int fromRms(Path dir) {
        int n = 0;
        try (Stream<Path> files = Files.walk(dir, 6)) {
            for (Path f : (Iterable<Path>) files::iterator) {
                Matcher m = SMALL.matcher(f.getFileName().toString());
                if (!m.matches()) continue;
                int id = Integer.parseInt(m.group(1));
                if (ItemIcons.cached(id)) continue;
                byte[] png = record(f);
                if (png != null && ItemIcons.put(id, png)) n++;
            }
        } catch (IOException e) {
            // nothing saved yet
        }
        return n;
    }

    /** The data of the first record of a microemu record store file: name, version, time, next id, then id, size. */
    static byte[] record(Path f) {
        try (DataInputStream in = new DataInputStream(Files.newInputStream(f))) {
            in.skipBytes(in.readUnsignedShort()); // name
            in.readInt();  // version
            in.readLong(); // last modified
            in.readInt();  // next record id
            in.readInt();  // record id
            int size = in.readInt();
            if (size <= 0 || size > 1 << 20) return null;
            byte[] b = new byte[size];
            in.readFully(b);
            return b;
        } catch (IOException e) {
            return null;
        }
    }

    private static int fromAtlases(Path dir, String gameJar) {
        if (gameJar == null || gameJar.isEmpty()) return 0;
        byte[] table = null;
        try (Stream<Path> files = Files.walk(dir, 6)) {
            for (Path f : (Iterable<Path>) files::iterator) {
                if (f.getFileName().toString().equals("vjNR_image.rs")) {
                    table = record(f);
                    if (table != null) break;
                }
            }
        } catch (IOException e) {
            return 0;
        }
        if (table == null) return 0;
        BufferedImage[] big = new BufferedImage[4];
        try (ZipFile jar = new ZipFile(new File(gameJar))) {
            for (int i = 0; i < 4; i++) {
                ZipEntry e = jar.getEntry("x1/img/Big" + i + ".png");
                if (e == null) continue;
                try (InputStream in = jar.getInputStream(e)) {
                    big[i] = ImageIO.read(new java.io.ByteArrayInputStream(unxor(readAll(in))));
                }
            }
        } catch (IOException e) {
            return 0;
        }
        int n = 0;
        try (DataInputStream in = new DataInputStream(new java.io.ByteArrayInputStream(table))) {
            int count = in.readShort();
            for (int id = 0; id < count; id++) {
                int atlas = in.readUnsignedByte();
                int x = in.readShort();
                int y = in.readShort();
                int w = in.readShort();
                int h = in.readShort();
                // the game uses an atlas entry only when it fits in 256 px (SmallImage.readImage)
                if (atlas > 3 || big[atlas] == null || x >= 256 || y >= 256 || w >= 256 || h >= 256 || w <= 0 || h <= 0
                    || x + w > big[atlas].getWidth() || y + h > big[atlas].getHeight() || ItemIcons.cached(id)) {
                    continue;
                }
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                ImageIO.write(big[atlas].getSubimage(x, y, w, h), "png", out);
                if (ItemIcons.put(id, out.toByteArray())) n++;
            }
        } catch (IOException e) {
            // a shorter table: what was read is kept
        }
        return n;
    }

    private static byte[] unxor(byte[] b) {
        for (int i = 0; i < b.length; i++) b[i] = (byte) (b[i] ^ XOR[i % XOR.length]);
        return b;
    }

    private static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int r;
        while ((r = in.read(buf)) > 0) out.write(buf, 0, r);
        return out.toByteArray();
    }
}
