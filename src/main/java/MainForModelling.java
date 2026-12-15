import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.apache.lucene.search.similarities.Similarity;

public class MainForModelling {

    public static void main(String[] args) throws IOException, InterruptedException {

//how many of the top are returned
final int RESULTS_RANGE = 10;

//model to use
        String model = "nomic-embed-text";
        
        Path path = VectorManager.path(model);        

        ModelRunner runner = new ModelRunner(model);

        SimilarityChecker checker = new SimilarityChecker(runner.getQuestionIDs(), runner.getQuestionVectors());

        List<String> results = checker.topMatches(RESULTS_RANGE); //should this be a different kind of list, or <Integer>?

        SimilarityChecker.save(path, results);


        
    }
}
