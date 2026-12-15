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

                        topSimilarResultsQueue.add(likenessScore);

                    } else if (likenessScore > topSimilarResultsQueue.peek()) {
                        topSimilarResultsQueue.poll();
                        topSimilarResultsQueue.add(likenessScore);

                    } // TODO - this only adds the score, not the Question ID, it need to collect
                      // _both_ the
                      // question ID and the likenessScore.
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
