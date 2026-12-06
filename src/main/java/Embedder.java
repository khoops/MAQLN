// import java.net.http.HttpClient;
// import java.util.List;

public class Embedder {
    
// reference to localhost, to get Ollama from running location (static final) never changes)
// Use HttpClient.newBuilder() with connectTimeout to give up if Ollama isn't responding 
// (Durtion in sconds, same as the API), then build()

// Make a new mapper (private, static, final)

// Make a new method called embed, 
// it returns a 3d array of floats (not doubles) (apparently floats are acceptable vs doubles and can assist speed) 
// the parameters are the model name as a String a list of strings (the text) and and integer for the batch size (the number
//     of items which will be considered for each loop, probably 50 to start)
// )

// defein the 3d array as a new instance of float[][] which looks at the size of the List<String> and sets it in the first position
// float[textBlocks.size()][];

// loop through the new float[][], using the size of textBlocks as the limter.

// For each pass
// cut out this batch
// build the JSON
// build the request
// send it
// check the status
// read the embeddings
// check the count
// store each vector in the correct place? 

public static Embedder.embed(String model, String[] texts, int batchSize) {

    
    returns float[][];
};
}

