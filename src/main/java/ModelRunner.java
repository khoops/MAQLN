
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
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

            float[][] vectors = Embedder.embed(model, questionTexts, BATCH_SIZE);
            {

            }

            //Debugging
            if (vectors != null) {
                System.out.println("Vectors written");

            }
        }
    }
}