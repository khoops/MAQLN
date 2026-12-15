import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import org.apache.lucene.util.VectorUtil;

/**
 * SimilarityChecker
 */
public class SimilarityChecker {

    // custom class for pairing IDs with scores.
    // for the sake of berevity the question ID of the question being compared is "id"
    // and the likeness score produced by comparing the central to the compared is "score"
    record SimilarityResultPair(String id, float score) {
    }

    // Map for accumulating each Question with it's top N similar questions
    private final static Map<String, PriorityQueue<SimilarityResultPair>> eachQuestionAndItsTopResults = new LinkedHashMap<>();

    public static Map<String, PriorityQueue<SimilarityChecker.SimilarityResultPair>> similarityChecker(
            List<String> questionIDs, float[][] questionVectors, int resultsRange) {

        int centralQuestionProgress = 0;

        for (String centralQuestionID : questionIDs) {
            int comparedQuestionProgress = 0;

            PriorityQueue<SimilarityResultPair> topSimilarResultsQueue = new PriorityQueue<>(
                    Comparator.comparingDouble(SimilarityResultPair::score));

            for (String comparedQuestionID : questionIDs) {
                if (comparedQuestionID != centralQuestionID) {
                    float likenessScore = VectorUtil.dotProduct(questionVectors[centralQuestionProgress],
                            questionVectors[comparedQuestionProgress]);

                    SimilarityResultPair resultsPair = new SimilarityResultPair(comparedQuestionID, likenessScore);

                    if (topSimilarResultsQueue.size() < resultsRange) {

                        topSimilarResultsQueue.add(resultsPair);

                    } else if (likenessScore > topSimilarResultsQueue.peek().score()) {
                        topSimilarResultsQueue.poll();
                        topSimilarResultsQueue.add(resultsPair);

                    }

                }
                comparedQuestionProgress++;
            }

            eachQuestionAndItsTopResults.put(centralQuestionID, topSimilarResultsQueue);
            centralQuestionProgress++;

            System.out.println("AQ #"+centralQuestionProgress+" run "+comparedQuestionProgress+" times @"+System.nanoTime());
            System.out.println();

        }
        return eachQuestionAndItsTopResults;
    }

}
