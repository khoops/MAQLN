
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ModelRunner {

    private static final int BATCH_SIZE = 50; // how many passed in at a time
    private final List<String> questionIDs = new ArrayList<>(); // for referencing wher the vectors come back
    private final List<String> questionTexts = new ArrayList<>(); // the questions
    private final List<String> answerPlainTexts = new ArrayList<>(); // the answers (unused for now) (note the original
                                                                     // JSON has the inconsitent "plain" naming
                                                                     // ocnvention)
    private float[][] questionVectors; // get text of question node of JSON from written documetn

    // getters for transferring to similarityChecker
    public List<String> getQuestionIDs() {
        return questionIDs;
    }

    public float[][] getQuestionVectors() {
        return questionVectors;
    }

    ModelRunner(String model) throws IOException, InterruptedException {

        ObjectMapper mapper = new ObjectMapper();

        try (JsonParser parser = mapper.createParser(new File("output/questions.json"))) {

            // debugger
            int counter = 0;
            System.out.println("JSONPArser reached " + counter);

            parser.nextToken();

            while ((parser.nextToken() == JsonToken.FIELD_NAME)

                    // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                    && (counter != 1000)) { // TODO the counter limit is for testing only
                // ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

                // debugger
                System.out.println("While cond. met @ " + counter);

                parser.nextToken();
                JsonNode question = mapper.readTree(parser);

                questionIDs.add(question.get("documentId").asText());
                questionTexts.add(question.get("questionText").asText());
                answerPlainTexts.add(question.get("answerPlainText").asText()); // Unusued for nowTODO activate these

                counter++;
            }

            // Path path = (method for defining path to model, including timestamp)

            Path path = VectorManager.path(model, "vector");

            // float[][] savedVectors= if savedVectors exists at path, load
            // (using method to pass into savedVectors[][]) saved vectors, otherwise, set
            // savedVectors to Null
            float[][] savedVectors = null;
            if (Files.exists(path)) {
                savedVectors = VectorManager.load(path, questionIDs);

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
