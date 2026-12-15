import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import org.apache.lucene.search.similarities.Similarity;

public class MainForModelling {

    public static void main(String[] args) throws IOException, InterruptedException {

//how many of the top are returned
final int RESULTS_RANGE = 10;

//model to use
        String model = "nomic-embed-text";
        
        Path path = VectorManager.path(model);        

        ModelRunner runner = new ModelRunner(model);

        Map<String,PriorityQueue<SimilarityChecker.SimilarityResultPair>> list = SimilarityChecker.similarityChecker(runner.getQuestionIDs(), runner.getQuestionVectors(),RESULTS_RANGE);

        List<String> results = checker.topMatches(RESULTS_RANGE); //should this be a different kind of list, or <Integer>?

        SimilarityChecker.save(path, results);


        
    }
}
