/**
 * One movie. A plain Java class (model) with a method to convert itself to JSON.
 */
public class Movie {

    String title;
    int year;
    String language;   // English, Hindi, Telugu, Tamil
    String genre;      // Comedy, Action, Drama, Romance, Family
    double imdbRating;
    String about;      // one-line description

    Movie(String title, int year, String language, String genre, double imdbRating, String about) {
        this.title = title;
        this.year = year;
        this.language = language;
        this.genre = genre;
        this.imdbRating = imdbRating;
        this.about = about;
    }

    String toJson() {
        return "{\"title\":\"" + Main.esc(title) + "\""
                + ",\"year\":" + year
                + ",\"language\":\"" + language + "\""
                + ",\"genre\":\"" + genre + "\""
                + ",\"rating\":" + imdbRating
                + ",\"about\":\"" + Main.esc(about) + "\"}";
    }
}
