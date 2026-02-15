import java.util.List;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        DataLoader loader = new DataLoader();
        loader.loadData("movies.csv");
        List<Movie> allMovies = loader.getMovies();
        float[] weights = loader.getWeights();
        if (allMovies.isEmpty() || weights == null)
        {
            System.out.println("Error: Could not initialize data. Please check movies.csv");
            return;
        }
        RecommenderLogic logic = new RecommenderLogic();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while (choice != 3)
        {
            printMenu();
            choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1)
            {
                handleMovieSelection(sc, allMovies, weights, logic);
            }
            else if (choice == 2)
            {
                handleCustomPreferences(sc, allMovies, weights, logic);
            }
        }
        System.out.println("Goodbye!");
        sc.close();
    }

    private static void printMenu()
    {
        System.out.println("\n--- מערכת המלצות סרטים ---");
        System.out.println("1. התאמה לפי סרט מהמאגר");
        System.out.println("2. התאמה לפי העדפות אישיות");
        System.out.println("3. יציאה");
        System.out.println("בחר אפשרות:");
    }

    private static void handleMovieSelection(Scanner sc, List<Movie> movies, float[] weights, RecommenderLogic logic)
    {
        for (int i = 0; i < movies.size(); i++)
        {
            System.out.println(i + ". " + movies.get(i).getTitle());
        }
        System.out.print("בחר אינדקס של סרט: ");
        int index = sc.nextInt();
        if (index >= 0 && index < movies.size())
        {
            Movie selected = movies.get(index);
            float[] targetFeatures = logic.getFeaturesArray(selected);
            List<Movie> results = logic.getRecommendations(movies, targetFeatures, weights, 3, selected.getTitle());
            printResults(results);
        }
        else
        {
            System.out.println("Invalid index.");
        }
    }

    private static void handleCustomPreferences(Scanner sc, List<Movie> movies, float[] weights, RecommenderLogic logic)
    {
        float[] userPrefs = new float[7];
        String[] labels = {"Action", "Comedy", "Emotion", "Thriller", "Horror", "CognitiveLoad", "MovieLength"};

        System.out.println("נא להזין דירוג (0-1) עבור הקטגוריות הבאות:");
        for (int i = 0; i < labels.length; i++)
        {
            System.out.print(labels[i] + ": ");
            userPrefs[i] = sc.nextFloat();
        }

        List<Movie> results = logic.getRecommendations(movies, userPrefs, weights, 3, null);
        printResults(results);
    }

    private static void printResults(List<Movie> results)
    {
        System.out.println();
        System.out.println("הסרטים המומלצים עבורך:");
        for (Movie m : results)
        {
            System.out.println("- " + m.getTitle());
        }
    }
}