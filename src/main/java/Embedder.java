import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.apache.lucene.util.VectorUtil;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Embedder {

    // reference to localhost, to get Ollama from running location (static final)
    // never changes)
    private static final URI OLLAMA_URL = URI.create("http://localhost:11434/api/embed");

    // Use HttpClient.newBuilder()
    private static final HttpClient HTTP = HttpClient.newBuilder()
            // with connectTimeout to give up if Ollama isn't
            // responding
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    // (Durtion in sconds, same as the API), then build()
    // Make a new mapper (private, static, final)

    private static final ObjectMapper MAPPER = new ObjectMapper();

    // Make a new method called embed,
    // it returns a 3d array of floats (not doubles) (apparently floats are
    // acceptable vs doubles and can assist speed)
    // the parameters are the model name as a String a list of strings (the text)
    // and and integer for the batch size (the number
    // of items which will be considered for each loop, probably 50 to start)
    // )
    public static float[][] embed(String model, List<String> texts, int batchSize)
            throws IOException, InterruptedException {

        // defein the 3d array as a new instance of float[][] which looks at the size of
        // the List<String> and sets it in the first position
        float[][] vectors = new float[texts.size()][];

        // loop through the new float[][], using the size of textBlocks as the limter.
        for (int start = 0; start < texts.size(); start += batchSize) {

            // For each pass
            // cut out this batch
            int end = Math.min(start + batchSize, texts.size()); // the end is defined as the point when the smallest
                                                                 // value
            // of the two, which accomodates the situation where there are fewer questions
            // than the batch
            List<String> batch = texts.subList(start, end);

            // build the JSON

            String json = MAPPER.writeValueAsString(Map.of("model", model, "input", batch));
            // build the request

            HttpRequest request = HttpRequest.newBuilder(OLLAMA_URL)
                    .header("Content-Type", "json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();
            // send it

            HttpResponse<String> response = HTTP.send(request, HttpResponse.BodyHandlers.ofString());
            // check the status for anything other than 200

            if (response.statusCode() != 200)
                throw new IOException("Following send attempt to Ollama: " +
                        response.statusCode() + " - " + response.body());
            {

                // read the embeddings
                JsonNode returned = MAPPER.readTree(response.body()).path("embeddings");

                // check the count
                if (returned.size() != batch.size()) {
                    throw new IOException("mismatched vectors vs questions value");

                }
                // add normalised values to vectors
                for (int i = 0; i < returned.size(); i++) {
                    vectors[start + i] = normalise(returned.get(i));
                }
                System.out.println("Embedding compelete: "+end+"@"+LocalDateTime.now());
            }
        }
        return vectors;
    }

//normalise function goes here

static float[] normalise(JsonNode numbers) {
    float[] v = new float[numbers.size()];
   
    for (int i = 0; i < v.length; i++) {
        v[i] = (float) numbers.get(i).asDouble();
    }
    return VectorUtil.l2normalize(v);
}

}
