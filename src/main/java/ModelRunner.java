
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

private static final int BATCH_SIZE = 50; // how many passed in at a time
private final String model; // the model, for Ollama
private final List<String> questionIDs = new ArrayList<>(); // for referencing wher the vectors come back
private final List<String> questionTexts = new ArrayList<>(); // the questions
private float[][] questionVectors; // get text of question node of JSON from written documetn

public class ModelRunner {
    ModelRunner(String model){


    
FileReader fr = new FileReader();


int progress;



while (questions.questionID != null) {

questions = fr.read("output\\questions.json");

        progress = batchSize + progress;

        for (Question question : questions) {

            if (questions[progress].questionText == "") {
                texts[] += question.get("questionText");

                questionIDs[] += question.get("questionID"); //this will remain in the correct order for later comparison
                progress++;
            }
        }
    }

float[][] vectors = Embedder.embed(model, texts, batchSize);{
     


    }}
}