package dev.taipt.manager.slot;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.account.Account;
import dev.taipt.manager.store.StoreWriter;

/**
 * A small text file kept per account (the capsule landing list, Tự đổi khu's zone ceilings): read back at login, written
 * when the game reports a new value (audit 2026-11-07 R4: the two copies in SlotController).
 */
final class AccountText {
    private AccountText() {
    }

    /** The file's text, trimmed; "" when missing or unreadable (logged with what it holds). */
    static String read(Path f, Account a, String what) {
        try {
            return Files.isRegularFile(f) ? new String(Files.readAllBytes(f), StandardCharsets.UTF_8).trim() : "";
        } catch (IOException e) {
            ManagerLog.warn(a, "không đọc được " + what + ": " + e);
            return "";
        }
    }

    /** Writes the text on the store thread (latest wins per file); a failure is logged with what it holds. */
    static void write(Path f, String text, Account a, String what) {
        byte[] data = text.getBytes(StandardCharsets.UTF_8);
        StoreWriter.shared().submit(f.toString(), 0, () -> {
            Files.createDirectories(f.getParent());
            Files.write(f, data);
        }, e -> ManagerLog.warn(a, "không lưu được " + what + ": " + e));
    }
}
