package dev.taipt.manager.mod;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * A mod group ("Nhóm mod"): feature values applied to every account in it (MODS.md section 3). A key that is absent
 * is not managed: the game keeps whatever it has. Immutable.
 */
public final class ModProfile {
    public final String id;
    public final String name;
    /** key -> value, plus "<key>.buf" for timed buffs. */
    public final Map<String, String> values;

    public ModProfile(String id, String name, Map<String, String> values) {
        this.id = id != null && !id.isEmpty() ? id : UUID.randomUUID().toString();
        this.name = name == null || name.trim().isEmpty() ? "Nhóm mod" : name.trim();
        this.values = Collections.unmodifiableMap(new LinkedHashMap<>(values));
    }

    public ModProfile withName(String newName) {
        return new ModProfile(id, newName, values);
    }

    public ModProfile withValues(Map<String, String> newValues) {
        return new ModProfile(id, name, newValues);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModProfile && id.equals(((ModProfile) o).id) && name.equals(((ModProfile) o).name)
            && values.equals(((ModProfile) o).values);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return name;
    }
}
