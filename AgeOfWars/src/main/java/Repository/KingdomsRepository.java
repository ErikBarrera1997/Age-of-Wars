package Repository;

import DataPath.KingdomsPath;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KingdomsRepository {

    private final Map<String, KingdomsPath> kingdomsMap = new HashMap<>();

    public KingdomsRepository(List<String> kingdoms) {
        for (String name : kingdoms) {
            // Por ahora path fijo, luego puedes personalizarlo
            kingdomsMap.put(name, new KingdomsPath(name, "/img/" + name.replace(" ", "_") + ".png"));
        }
    }

    public Map<String, KingdomsPath> getKingdomsMap() {
        return kingdomsMap;
    }
}
