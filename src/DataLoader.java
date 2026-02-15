import java.io.*;
import java.util.*;

public class DataLoader
{
    private List<Movie> movies;
    private float[] weights;

    public DataLoader()
    {
        this.movies = new ArrayList<>();
    }

    public void loadData(String fileName)
    {
        File file = new File(fileName);
        try (BufferedReader br = new BufferedReader(new FileReader(file)))
        {
            String line = br.readLine();
            while ((line = br.readLine()) != null)
            {
                String[] values = line.split(",");
                if (values.length < 8) continue;
                String title = values[0];
                float[] attributes = extractAttributes(values);
                if (title.equalsIgnoreCase("Weights"))
                {
                    this.weights = attributes;
                }
                else
                {
                    this.movies.add(new Movie(
                            title,
                            attributes[0],
                            attributes[1],
                            attributes[2],
                            attributes[3],
                            attributes[4],
                            attributes[5],
                            attributes[6]
                    ));
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Error: Could not read file " + fileName);
        }
    }

    private float[] extractAttributes(String[] values)
    {
        float[] attrs = new float[7];
        for (int i = 0; i < 7; i++)
        {
            attrs[i] = Float.parseFloat(values[i + 1]);
        }
        return attrs;
    }

    public List<Movie> getMovies()
    {
        return movies;
    }

    public float[] getWeights()
    {
        return weights;
    }
}