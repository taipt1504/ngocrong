package dev.taipt.manager.ui.shell;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;

/** Palette matching without diacritics (docs/design/control-manager.md 3.3, CommandPaletteTest of 4.3). */
public class CommandPaletteTest {
    private static Command cmd(String title, String keywords) {
        return new Command(title, title, "Lệnh", keywords, null, () -> { }, null);
    }

    @Test
    public void foldDropsMarksAndTheDStroke() {
        assertEquals("dang nhap tk 2", Fold.fold("Đăng nhập TK 2"));
        assertEquals("cau hinh do hoa", Fold.fold("Cấu hình đồ hoạ"));
        assertEquals("dung tat ca", Fold.fold("DỪNG TẤT CẢ"));
        assertEquals("", Fold.fold(null));
    }

    @Test
    public void typedWithoutMarksFindsTheVietnameseTitle() {
        CommandRegistry r = new CommandRegistry();
        r.add(cmd("Đăng nhập TK 12", ""));
        r.add(cmd("Thoát TK 2", ""));
        r.add(cmd("Đăng nhập TK 2", ""));
        List<Command> hits = r.search("dang nhap tk 2", 10);
        assertEquals("Đăng nhập TK 2", hits.get(0).title);
        assertEquals(2, hits.size()); // TK 12 still matches, below; Thoát does not
        assertEquals("Đăng nhập TK 12", hits.get(1).title);
    }

    @Test
    public void everyWordMustMatchAndKeywordsCount() {
        CommandRegistry r = new CommandRegistry();
        r.add(cmd("Dừng tất cả", "khẩn cấp stop"));
        r.add(cmd("Tàn sát", "farm quái"));
        assertTrue(r.search("tan sat", 5).get(0).title.equals("Tàn sát"));
        assertEquals("Tàn sát", r.search("farm", 5).get(0).title);
        assertEquals("Dừng tất cả", r.search("khan cap", 5).get(0).title);
        assertTrue(r.search("tan dung", 5).isEmpty());
    }

    @Test
    public void titleWordStartsRankAboveInnerMatchesAndDisabledAreHidden() {
        CommandRegistry r = new CommandRegistry();
        r.add(cmd("Xoá nhóm", ""));
        r.add(cmd("Nhóm mod", ""));
        r.add(new Command("x", "Nhóm khoá", "Lệnh", "", null, () -> { }, () -> false));
        List<Command> hits = r.search("nhom", 5);
        assertEquals("Nhóm mod", hits.get(0).title);
        assertFalse(hits.toString().contains("khoá"));
    }

    @Test
    public void providersAreAskedOnSearchAndABlankQueryListsFixedCommands() {
        CommandRegistry r = new CommandRegistry();
        r.add(cmd("Bảng lệnh", ""));
        List<Command> dynamic = new ArrayList<>(Arrays.asList(cmd("Chi tiết TK 3", "")));
        r.addProvider(() -> dynamic);
        assertEquals(1, r.search("", 10).size());
        assertEquals("Chi tiết TK 3", r.search("chi tiet", 10).get(0).title);
        dynamic.add(cmd("Chi tiết TK 4", ""));
        assertEquals(2, r.search("chi tiet", 10).size());
    }

    @Test
    public void runHonoursEnabled() {
        int[] ran = {0};
        boolean[] on = {false};
        CommandRegistry r = new CommandRegistry();
        r.add(new Command("a", "A", "Lệnh", "", null, () -> ran[0]++, () -> on[0]));
        assertFalse(r.run("a"));
        on[0] = true;
        assertTrue(r.run("a"));
        assertEquals(1, ran[0]);
        assertFalse(r.run("missing"));
    }
}
