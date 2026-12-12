import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Time;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class VectorManager {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT); // one line for each ID, with arrays following on the same
                                                         // line.

    // path defining method, takes (model)

    public static Path path(String model) {
        {
            String cleanedName = model.replace("^\\.+", "").replaceAll("[\\\\/:*?\"<>|]", "");
            return Path.of("output", cleanedName + " vectors" + ".json");
        }
    }

    // save method (path, list<String> of IDs float[][] vectors)
    static void save(Path path, List<String> questionIds, float[][] questionVectors) throws IOException {
        Files.createDirectories(path.getParent());

        // LinkedHashMap retains the order of insertins
        Map<String, float[]> byId = new LinkedHashMap<>();
        for (int i = 0; i < questionIds.size(); i++) {
            byId.put(questionIds.get(i), questionVectors[i]);

        }

        MAPPER.writeValue(path.toFile(), byId);

    }

    // load method, takes (path, count of vectors)
    // returns null if IDs are wrong
    public static float[][] load(Path path, int size) {
        return null;

    }

}
