import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

    // Map for accumulating each Question with it's top N similar questions
    private final static Map<String, PriorityQueue<SimilarityResultPair>> eachQuestionAndItsTopResults = new LinkedHashMap<>();

    
    public static Map<String,PriorityQueue<SimilarityChecker.SimilarityResultPair>> similarityChecker(List<String> questionIDs, float[][] questionVectors, int resultsRange) {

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
                eachQuestionAndItsTopResults.put(centralQuestionID, topSimilarResultsQueue);
                centralQuestionProgress++;

                System.out.println(eachQuestionAndItsTopResults.toString());
            }
        }
        return eachQuestionAndItsTopResults;
    }

    // public List<String> topMatches(int resultsRange) {

    // List<String> results;

    // return void;

    // }

}
