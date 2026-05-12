package Repository;

import DataPath.KingdomsPath;
import MenuActions.Reader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KingdomsRepository {

    private static final HashMap<String, KingdomsPath> KINGDOMS_MAP = new HashMap<>();
    private static final List<String> KINGDOM_NAMES = new ArrayList<>();
    private static boolean loaded;

    public KingdomsRepository() {
        ensureLoaded();
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }

        List<String> kingdoms = Reader.readKingdoms().orElse(List.of());
        for (String name : kingdoms) {
            KINGDOM_NAMES.add(name);
            KINGDOMS_MAP.put(name, new KingdomsPath(name, "/img/" + name.replace(" ", "_") + ".png"));
        }

        loaded = true;
    }

    public Map<String, KingdomsPath> getKingdomsMap() {
        return Map.copyOf(KINGDOMS_MAP);
    }

    public List<String> getKingdomNames() {
        return List.copyOf(KINGDOM_NAMES);
    }
}
