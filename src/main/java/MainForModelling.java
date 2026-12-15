import java.io.IOException;
import java.util.Map;
import java.util.PriorityQueue;

public class MainForModelling {

    public static void main(String[] args) throws IOException, InterruptedException {

        // how many of the top are returned
        final int RESULTS_RANGE = 10;

        // model to use
        String model = "nomic-embed-text";

        ModelRunner runner = new ModelRunner(model);

        Map<String, PriorityQueue<SimilarityChecker.SimilarityResultPair>> resultsList = SimilarityChecker
                .similarityChecker(runner.getQuestionIDs(), runner.getQuestionVectors(), RESULTS_RANGE);

        SimilarityResultsManager.save(resultsList, model);

    }
}
