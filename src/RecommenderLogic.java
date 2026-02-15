import java.util.*;
public class RecommenderLogic
{
    public static double calculateSimilarity(float[] f1, float[] f2, float[] w)
    {
        if (f1.length != f2.length || f1.length != w.length || f1.length == 0)
        {
            throw new IllegalArgumentException("Arrays must have equal length and not be empty");
        }
        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;
        for (int i = 0; i < f1.length; i++)
        {
            double weight = w[i];
            dotProduct += weight * f1[i] * f2[i];
            normA += weight * Math.pow(f1[i], 2);
            normB += weight * Math.pow(f2[i], 2);
        }

        if (normA == 0 || normB == 0)
        {
            return 0;
        }
        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    public static List<Movie> getRecommendations(List<Movie> allMovies, float[] targetFeatures, float[] weights, int amountOfMovies, String originalTitle)
    {
        Map<Movie, Double> movieScores = new HashMap<>();
        for (Movie m : allMovies)
        {
            if (m.getTitle().equalsIgnoreCase(originalTitle))
            {
                continue;
            }
            float[] currentMovieFeatures = getFeaturesArray(m);
            double similarity = calculateSimilarity(targetFeatures, currentMovieFeatures, weights);
            movieScores.put(m, similarity);
        }

        List<Movie> sortedMovies = new ArrayList<>(movieScores.keySet());

        sortedMovies.sort((m1, m2) -> Double.compare(movieScores.get(m2), movieScores.get(m1)));

        int limit = Math.min(amountOfMovies, sortedMovies.size());
        return sortedMovies.subList(0, limit);
    }

    public static float[] getFeaturesArray(Movie m)
    {
        return new float[]
                {
                        m.getAction(),
                        m.getComedy(),
                        m.getEmotion(),
                        m.getThriller(),
                        m.getHorror(),
                        m.getCognitiveLoad(),
                        m.getMovieLength()
                };
    }
}