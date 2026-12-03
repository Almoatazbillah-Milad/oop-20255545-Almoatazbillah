public class Movie {
    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        this.movieTitle = "Untitled";
        this.director = "Unknown";
        this.rating = 0.0;
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        if (newRating >= 0.0 && newRating <= 10.0) {
            this.rating = newRating;
        }
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }
}
