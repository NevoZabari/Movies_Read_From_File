import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
public class RecommendationEngineTest
{
    @Test
    @DisplayName("בדיקת וקטורים זהים - דמיון מושלם")
    public void testIdenticalVectors()
    {
        float[] v1 = {1.0f, 0.5f, 0.2f};
        float[] v2 = {1.0f, 0.5f, 0.2f};
        float[] weights = {1.0f, 1.0f, 1.0f};

        double similarity = RecommenderLogic.calculateSimilarity(v1, v2, weights);

        assertEquals(1.0, similarity, 0.0001);
    }

    @Test
    @DisplayName("בדיקת וקטורים ניצבים - חוסר דמיון מוחלט")
    public void testOrthogonalVectors()
    {
        float[] v1 = {1.0f, 0.0f, 0.0f};
        float[] v2 = {0.0f, 1.0f, 1.0f};
        float[] weights = {1.0f, 1.0f, 1.0f};

        double similarity = RecommenderLogic.calculateSimilarity(v1, v2, weights);

        assertEquals(0.0, similarity, 0.0001);
    }

    @Test
    @DisplayName("בדיקת דמיון משוקלל - השפעת המשקלים")
    public void testWeightedSimilarity()
    {
        float[] movieA = {1.0f, 0.0f};
        float[] movieB = {0.0f, 1.0f};
        float[] weights = {1.0f, 0.0001f};

        double similarity = RecommenderLogic.calculateSimilarity(movieA, movieB, weights);
        assertTrue(similarity < 0.1);
    }

    @Test
    @DisplayName("בדיקת תקינות אורך הוקטורים - זריקת שגיאה")
    public void testInvalidVectorLength()
    {
        float[] v1 = {1.0f, 0.5f};
        float[] v2 = {1.0f, 0.5f, 0.3f};
        float[] weights = {1.0f, 1.0f};

        assertThrows(IllegalArgumentException.class, () ->
        {
            RecommenderLogic.calculateSimilarity(v1, v2, weights);
        });
    }
}