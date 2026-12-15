import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

import org.apache.lucene.util.VectorUtil;

/**
 * SimilarityChecker
 */
public class SimilarityChecker {

    // custom class for pairing IDs with scores
    record SimilarityResultPair(String questionIdForSimilarityResultPair, float likenessScoreForSimilarityResultPair) {
    }

    public SimilarityChecker(List<String> questionIDs, float[][] questionVectors, int resultsRange) {
        int centralQuestionProgress = 0;

        for (String centralQuestionID : questionIDs) {
            int comparedQuestionProgress = 0;

            PriorityQueue<SimilarityResultPair> topSimilarResultsQueue = new PriorityQueue<>(
                    Comparator.comparingDouble(SimilarityResultPair::likenessScoreForSimilarityResultPair));

            for (String comparedQuestionID : questionIDs) {
                if (comparedQuestionID != centralQuestionID) {
                    float likenessScore = VectorUtil.dotProduct(questionVectors[centralQuestionProgress],
                            questionVectors[comparedQuestionProgress]);

                    SimilarityResultPair resultsPair = new SimilarityResultPair(comparedQuestionID, likenessScore);

                    if (topSimilarResultsQueue.size() < resultsRange) {

                        topSimilarResultsQueue.add(resultsPair);

                    } else if (likenessScore > topSimilarResultsQueue.peek().likenessScoreForSimilarityResultPair()) {
                        topSimilarResultsQueue.poll();
                        topSimilarResultsQueue.add(resultsPair);

                }

            }
            centralQuestionProgress++;
        }
    }

    public List<String> topMatches(int resultsRange) {

        List<String> results;

        return results;

    }

}
