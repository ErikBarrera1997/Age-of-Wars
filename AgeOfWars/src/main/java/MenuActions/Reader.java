package MenuActions;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Optional;

public class Reader {

    public static Optional<List<String>> readKingdoms() {
        Gson gson = new Gson();
        try (InputStreamReader reader = new InputStreamReader(
                Reader.class.getResourceAsStream("./data/kingdoms.json"), "UTF-8")) {

            if (reader == null) {
                // Archivo no encontrado
                return Optional.empty();
            }

            JsonObject obj = gson.fromJson(reader, JsonObject.class);
            if (obj == null || !obj.has("kingdoms")) {
                // JSON vacío o sin la clave esperada
                return Optional.empty();
            }

            Type listType = new TypeToken<List<String>>() {}.getType();
            List<String> kingdoms = gson.fromJson(obj.get("kingdoms"), listType);

            return Optional.ofNullable(kingdoms);
        } catch (Exception e) {
            // Cualquier error de parsing o IO
            return Optional.empty();
        }
    }
}
