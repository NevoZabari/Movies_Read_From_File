public class Movie {
    private String Title;
    private float Action;
    private float Comedy;
    private float Emotion;
    private float Thriller;
    private float Horror;
    private float CognitiveLoad;
    private float MovieLength;

    public Movie(String Title,float Action,float Comedy,float Emotion,
                 float Thriller,float Horror,float CognitiveLoad,float MovieLength)
    {
        this.Title = Title;
        this.Action = Action;
        this.Comedy = Comedy;
        this.Emotion = Emotion;
        this.Thriller = Thriller;
        this.Horror = Horror;
        this.CognitiveLoad = CognitiveLoad;
        this.MovieLength = MovieLength;
    }

    public float getAction() {
        return Action;
    }

    public String getTitle() {
        return Title;
    }

    public float getComedy() {
        return Comedy;
    }

    public float getCognitiveLoad() {
        return CognitiveLoad;
    }

    public float getEmotion() {
        return Emotion;
    }

    public float getHorror() {
        return Horror;
    }

    public float getMovieLength() {
        return MovieLength;
    }

    public float getThriller() {
        return Thriller;
    }
}
