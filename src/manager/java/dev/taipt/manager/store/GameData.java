package dev.taipt.manager.store;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The game data tables bundled with the manager (docs/research/data/*.tsv, copied in by the build): rows of
 * tab-separated columns, header first. They give names and icon ids before any character has been in game.
 */
public final class GameData {
    private GameData() {
    }

    /** The rows of a bundled table without its header; empty when it is missing. */
    public static List<String[]> rows(String name) {
        try (InputStream in = GameData.class.getResourceAsStream(name)) {
            if (in == null) return Collections.emptyList();
            BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            List<String[]> out = new ArrayList<>();
            String line = r.readLine(); // header
            while ((line = r.readLine()) != null) {
                if (!line.isEmpty()) out.add(line.split("\t", -1));
            }
            return out;
        } catch (IOException e) {
            return Collections.emptyList();
        }
    }
}
