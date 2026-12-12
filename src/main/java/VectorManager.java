import java.nio.file.Path;
import java.sql.Time;
import java.time.LocalTime;
import java.util.List;

public class VectorManager {

    // path defining method, takes (model)

    public static Path path(String model) {
        {
            String cleanedName = model.replace("^\\.+", "").replaceAll("[\\\\/:*?\"<>|]", "");
            return Path.of("output",cleanedName + " vectors"+".bin");
        }
    }

    // save method (path, list<String> of IDs float[][] vectors)
    public static void save(Path path, List<String> questionIDs, float[][] questionVectors) {
    }

    // File.createDirectories(file.getParent())

    // data output(buffered data output(file))

    // for every vector {
    // out.wirteUTF(ids.get(i))
    // for float in vectors[i] {
    // out.writeFloat
    // }
    // }

    // load method, takes (path, count of vectors)
    // returns null if vector numbers wrong? no, need this to be more specific, have
    // another think
    public static float[][] load(Path path, int size) {
        return null;

    }

}
