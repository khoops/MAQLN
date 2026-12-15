
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class VectorManager {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT); // one line for each ID, with arrays following on the same
                                                         // line.

    /**
     * generates the path of the vector storage file by taking the model name,
     * cleaning it, and adding
     * "vectors.json"
     * 
     * @param model
     * @return
     */
    public static Path path(String model, String outputType) {
        {
            String cleanedName = model.replace("^\\.+", "").replaceAll("[\\\\/:*?\"<>|]", "");
            return Path.of("output", cleanedName + outputType + ".json");
        }
    }

    /**
     * saves LinkedhashMap of vectors to file
     * 
     * @param path
     * @param questionIds
     * @param questionVectors
     * @throws IOException
     */

    static void save(Path path, List<String> questionIds, float[][] questionVectors) throws IOException {
        Files.createDirectories(path.getParent());

        // LinkedHashMap retains the order of insertins
        Map<String, float[]> byId = new LinkedHashMap<>();
        for (int i = 0; i < questionIds.size(); i++) {
            byId.put(questionIds.get(i), questionVectors[i]);

        }

        MAPPER.writeValue(path.toFile(), byId);

    }

    /**
     * creates an empty reference class called VectorMapType which extends
     * TypeReference, this allows Jackson to know that the read output should be in
     * float[], which it would default to double if not defined at runtime
     * if the size of the extant file and the called list are not the same size null
     * is returned as the ModelRunner determines the list ought to be saved as a new
     * file, otherwise it runs
     * through each questionID and cheks to see if there are any mismathches.
     * 
     * @param path
     * @param expectedQuestionIds
     * @return
     * @throws StreamReadException
     * @throws DatabindException
     * @throws IOException
     */
    public static float[][] load(Path path, List<String> expectedQuestionIds)
            throws StreamReadException, DatabindException, IOException {

        class VectorMapType extends TypeReference<LinkedHashMap<String, float[]>> {
        } // required to allow Jackson to consistently read as floats rather than doubles,
          // which it would default to wer this not here
          // due to type earasure, which removes the definitons at runntime which were
          // only used at comple (it's rather obscure, but necessary)
        ;

        Map<String, float[]> byId = MAPPER.readValue(path.toFile(),
                new VectorMapType());

        if (byId.size() != expectedQuestionIds.size()) {
            return null;
        }

        float[][] vectors = new float[byId.size()][];

        int i = 0;

        for (Map.Entry<String, float[]> entry : byId.entrySet()) {
            if (!entry.getKey().equals((expectedQuestionIds.get(i)))) {
                return null;
            }
            vectors[i] = entry.getValue();
            i++;
        }
        return vectors;
    }
}
