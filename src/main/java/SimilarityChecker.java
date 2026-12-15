import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

import org.apache.lucene.util.VectorUtil;



/**
 * SimilarityChecker
 */
public class SimilarityChecker {

    public SimilarityChecker(List<String> questionIDs, float[][] questionVectors, int resultsRange) {
        int centralQuestionProgress = 0;

        for (String centralQuestionID : questionIDs) {
            int comparedQuestionProgress = 0;
           
            PriorityQueue<Float> topMatchesQueue = new PriorityQueue<>();

            for (String comparedQuestionID : questionIDs) {
                if (comparedQuestionID != centralQuestionID) {
                    float likenessScore = VectorUtil.dotProduct(questionVectors[centralQuestionProgress],
                            questionVectors[comparedQuestionProgress]);

                    if (topMatchesQueue.size() < resultsRange) {

                        topMatchesQueue.add(likenessScore);

                    } else if (likenessScore > topMatchesQueue.peek()) {
                        topMatchesQueue.poll();
                        topMatchesQueue.add(likenessScore);

                    } //TODO - this only adds the score, not the Question ID, it need to collect _both_ the 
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
