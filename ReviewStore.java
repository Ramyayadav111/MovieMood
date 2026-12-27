import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves user reviews to a plain text file (reviews.txt) - no database needed.
 * One review per line:  time | name | email | movie | rating | matched | comment
 */
public class ReviewStore {

    static final Path FILE = Paths.get("reviews.txt");

    static synchronized void save(String name, String email, String movie,
                                  int rating, String matched, String comment) throws IOException {
        String line = String.join(" | ",
                LocalDateTime.now().withNano(0).toString(),
                clean(name), clean(email), clean(movie),
                String.valueOf(rating), clean(matched), clean(comment))
                + System.lineSeparator();

        Files.write(FILE, line.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        System.out.println("New review saved for: " + movie);
    }

    static synchronized List<String[]> readAll() throws IOException {
        List<String[]> rows = new ArrayList<>();
        if (!Files.exists(FILE)) return rows;

        for (String line : Files.readAllLines(FILE, StandardCharsets.UTF_8)) {
            String[] parts = line.split(" \\| ", -1);
            if (parts.length == 7) rows.add(parts);
        }
        return rows;
    }

    /** Removes characters that would break our one-line format. */
    static String clean(String s) {
        return s.replace("|", "/").replace("\r", " ").replace("\n", " ").trim();
    }
}
