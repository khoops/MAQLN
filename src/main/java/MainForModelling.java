import java.io.IOException;

import org.apache.lucene.search.similarities.Similarity;

public class MainForModelling {

    public static void main(String[] args) throws IOException, InterruptedException {

//how many of the top are returned
final int RESULTS_RANGE = 10;

//model to use
        String model = "nomic-embed-text";

        
        ModelRunner runner = new ModelRunner(model);

        SimilarityChecker = new SimilarityChecker(runner.getQuestionIDs(), runner.getQuestionVectors));

        results = checker.topMatches(RESULTS_RANGE);

        finder.save(path, results);


        
    }
}
