package Repository;

import DataPath.MapPath;
import MenuActions.Reader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapRepository {

    private static final HashMap<String, MapPath> MAPS_MAP = new HashMap<>();
    private static final List<String> MAP_NAMES = new ArrayList<>();
    private static boolean loaded;

    public MapRepository() {
        ensureLoaded();
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }

        List<String> maps = Reader.readMaps().orElse(List.of());
        for (String name : maps) {
            MAP_NAMES.add(name);
            MAPS_MAP.put(name, new MapPath(name, "/img/" + name.replace(" ", "_") + ".png"));
        }

        loaded = true;
    }

    public Map<String, MapPath> getMapsMap() {
        return Map.copyOf(MAPS_MAP);
    }

    public List<String> getMapNames() {
        return List.copyOf(MAP_NAMES);
    }
}
