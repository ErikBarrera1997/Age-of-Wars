package MenuActions;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

public class Reader {

    private static final Gson GSON = new Gson();
    private static final Type LIST_TYPE = new TypeToken<List<String>>() {}.getType();

    public static Optional<List<String>> readKingdoms() {
        return readStringList("/data/kingdoms.json", "kingdoms");
    }

    public static Optional<List<String>> readMaps() {
        return readStringList("/data/maps.json", "maps");
    }

    private static Optional<List<String>> readStringList(String resourcePath, String arrayKey) {
        InputStream inputStream = Reader.class.getResourceAsStream(resourcePath);
        if (inputStream == null) {
            return Optional.empty();
        }

        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            JsonObject jsonObject = GSON.fromJson(reader, JsonObject.class);
            if (jsonObject == null || !jsonObject.has(arrayKey)) {
                return Optional.empty();
            }

            List<String> items = GSON.fromJson(jsonObject.get(arrayKey), LIST_TYPE);
            return Optional.ofNullable(items);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
