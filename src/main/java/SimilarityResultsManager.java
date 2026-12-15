import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.PriorityQueue;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

/**
 * SimilarityResultsManager
 */
public class SimilarityResultsManager {

     private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT); // one line for each ID, with arrays following on the same
                                                         // line.
    public static void save(Map<String, PriorityQueue<SimilarityChecker.SimilarityResultPair>> resultsList,
            String model) throws StreamWriteException, DatabindException, IOException {
        Path path = VectorManager.path(model, "similarity results");

        Files.createDirectories(path.getParent());
        
        for (int i = 0; i < resultsList.size(); i++) {
                  MAPPER.writeValue(path.toFile(), resultsList.toString());
            }
        }

     
    }
