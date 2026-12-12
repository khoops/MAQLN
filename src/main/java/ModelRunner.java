
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ModelRunner {

    private static final int BATCH_SIZE = 50; // how many passed in at a time
    private final List<String> questionIDs = new ArrayList<>(); // for referencing wher the vectors come back
    private final List<String> questionTexts = new ArrayList<>(); // the questions
    private final List<String> answerTexts = new ArrayList<>(); // the answers (unused for now)
    private float[][] questionVectors; // get text of question node of JSON from written documetn

    ModelRunner(String model) throws IOException, InterruptedException {

        ObjectMapper mapper = new ObjectMapper();

        try (JsonParser parser = mapper.createParser(new File("output/questions.json"))) {

            while (parser.nextToken() == JsonToken.FIELD_NAME) {

                parser.nextToken();
                JsonNode question = mapper.readTree(parser);

                questionIDs.add(question.get("documentId").asText());
                questionTexts.add(question.get("questionText").asText());
                answerTexts.add(question.get("answerText").asText()); // Unusued for nowTODO activate these

            }

            // Path path = (method for defining path to model, including timestamp)

            Path path = VectorManager.path(model);

            // float[][] savedVectors= if savedVectors exists at path, load
            // (using method to pass into savedVectors[][]) saved vectors, otherwise, set
            // savedVectors to Null
            float[][] savedVectors = null;
            if (Files.exists(path)) {
                savedVectors = VectorManager.load(path, questionIDs.size());

            }
            // if savedVectors != null then { questionVectrs = savedVectors } else
            if (savedVectors != null) {
                questionVectors = savedVectors;

            } else {
                questionVectors = Embedder.embed(model, questionTexts, BATCH_SIZE);

                // use method to save with params (path, questionIDs and questionVectors)
                VectorManager.save(path, questionIDs, questionVectors);
            }
            // Debugging
            if (questionVectors != null) {
                System.out.println("Vectors written");

            }
        }

    }
}
