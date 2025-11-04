// AIRecommendationSystem.java
// -------------------------------------------------------
// 🤖 AI-Based Recommendation System using Apache Mahout
// Author: [Your Name]
// Description:
// A single-file Java program demonstrating an AI-based
// recommendation engine that suggests products/content
// based on user preferences using collaborative filtering.
//
// -------------------------------------------------------

import org.apache.mahout.cf.taste.common.TasteException;
import org.apache.mahout.cf.taste.impl.model.*;
import org.apache.mahout.cf.taste.impl.similarity.*;
import org.apache.mahout.cf.taste.impl.neighborhood.*;
import org.apache.mahout.cf.taste.impl.recommender.*;
import org.apache.mahout.cf.taste.model.*;
import org.apache.mahout.cf.taste.neighborhood.*;
import org.apache.mahout.cf.taste.recommender.*;
import org.apache.mahout.cf.taste.similarity.*;

import java.util.*;

public class AIRecommendationSystem {

    public static void main(String[] args) {
        try {
            System.out.println("🤖 AI-Based Recommendation System Started...\n");

            // 1️⃣ Create in-memory user preference data
            // Format: (UserID, ItemID, PreferenceValue)
            FastByIDMap<PreferenceArray> preferenceData = new FastByIDMap<>();

            // Sample data (User → Product ratings)
            preferenceData.put(1L, new GenericUserPreferenceArray(Arrays.asList(
                    new GenericPreference(1L, 101L, 4.0f),
                    new GenericPreference(1L, 102L, 3.5f),
                    new GenericPreference(1L, 103L, 5.0f)
            )));
            preferenceData.put(2L, new GenericUserPreferenceArray(Arrays.asList(
                    new GenericPreference(2L, 101L, 2.5f),
                    new GenericPreference(2L, 104L, 4.5f)
            )));
            preferenceData.put(3L, new GenericUserPreferenceArray(Arrays.asList(
                    new GenericPreference(3L, 102L, 4.0f),
                    new GenericPreference(3L, 103L, 4.5f),
                    new GenericPreference(3L, 104L, 3.0f)
            )));
            preferenceData.put(4L, new GenericUserPreferenceArray(Arrays.asList(
                    new GenericPreference(4L, 101L, 5.0f),
                    new GenericPreference(4L, 104L, 4.0f)
            )));

            // Create data model
            DataModel model = new GenericDataModel(preferenceData);

            // 2️⃣ Define similarity metric
            UserSimilarity similarity = new PearsonCorrelationSimilarity(model);

            // 3️⃣ Define neighborhood (similar users)
            UserNeighborhood neighborhood = new NearestNUserNeighborhood(2, similarity, model);

            // 4️⃣ Build the recommender
            Recommender recommender = new GenericUserBasedRecommender(model, neighborhood, similarity);

            // 5️⃣ Generate top 3 recommendations for a sample user
            int userID = 1;
            List<RecommendedItem> recommendations = recommender.recommend(userID, 3);

            // 6️⃣ Display recommendations
            System.out.println("=== 🎯 Recommended Products for User " + userID + " ===");
            if (recommendations.isEmpty()) {
                System.out.println("No recommendations available.");
            } else {
                for (RecommendedItem rec : recommendations) {
                    System.out.printf("Product ID: %d | Predicted Preference: %.2f%n",
                            rec.getItemID(), rec.getValue());
                }
            }

            System.out.println("\n✅ Recommendation Process Completed Successfully!");

        } catch (TasteException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }
    }
}
