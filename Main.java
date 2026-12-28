import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * MovieMood - main class.
 *
 * Starts a small web server using ONLY the JDK (no external libraries).
 *   - Frontend: HTML/CSS/JS pages are served from the "web" folder.
 *   - Backend : URLs starting with /api/... are handled by the methods below.
 *
 * Run:  javac *.java   then   java Main   then open http://localhost:8080
 */
public class Main {
static final int PORT = Integer.parseInt(
    System.getenv().getOrDefault("PORT", "8080")
);
    static final String WEB_FOLDER = "web";

    public static void main(String[] args) throws IOException {
       HttpServer server = HttpServer.create(
    new InetSocketAddress("0.0.0.0", PORT), 0
);

        // ---- Backend API routes ----
        server.createContext("/api/login", Main::handleLogin);          // Step 1
        server.createContext("/api/mood", Main::handleMood);            // Steps 2 + 3
        server.createContext("/api/movies", Main::handleMovies);        // Step 4
        server.createContext("/api/saveReview", Main::handleSaveReview); // Step 5
        server.createContext("/api/allReviews", Main::handleAllReviews); // Bonus: see all reviews

        // ---- Everything else = frontend files (HTML, CSS, JS) ----
        server.createContext("/", Main::handleStaticFile);

        server.start();
        System.out.println("MovieMood is running!  Open http://localhost:" + PORT + " in your browser.");
    }

    // ================= STEP 1: LOGIN =================
    static void handleLogin(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) { sendJson(ex, 405, "{\"message\":\"Use POST\"}"); return; }

        Map<String, String> form = readForm(ex);
        String name = form.getOrDefault("name", "").trim();
        String email = form.getOrDefault("email", "").trim();

        // Any email is accepted - it only needs to look like something@something
        if (name.isEmpty() || !email.matches("[^\\s@]+@[^\\s@]+")) {
            sendJson(ex, 400, "{\"success\":false,\"message\":\"Please enter your name and an email like anything@anything.com\"}");
            return;
        }

        System.out.println("Login: " + name + " <" + email + ">");
        sendJson(ex, 200, "{\"success\":true,\"name\":\"" + esc(name) + "\"}");
    }

    // ================= STEPS 2 + 3: ANSWERS -> MOOD =================
    static void handleMood(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) { sendJson(ex, 405, "{\"message\":\"Use POST\"}"); return; }

        Map<String, String> answers = readForm(ex);
        MoodAnalyzer.MoodResult result = MoodAnalyzer.analyze(answers);
        sendJson(ex, 200, result.toJson());
    }

    // ================= STEP 4: MOVIE SUGGESTIONS =================
    static void handleMovies(HttpExchange ex) throws IOException {
        Map<String, String> query = parseQuery(ex.getRequestURI().getRawQuery());
        String genre = query.getOrDefault("genre", "Comedy");
        String language = query.getOrDefault("language", "English");

        List<Movie> movies = MovieDatabase.suggest(genre, language);

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < movies.size(); i++) {
            if (i > 0) json.append(",");
            json.append(movies.get(i).toJson());
        }
        json.append("]");
        sendJson(ex, 200, json.toString());
    }

    // ================= STEP 5: SAVE A REVIEW =================
    static void handleSaveReview(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) { sendJson(ex, 405, "{\"message\":\"Use POST\"}"); return; }

        Map<String, String> form = readForm(ex);
        String movie = form.getOrDefault("movie", "").trim();
        int rating;
        try {
            rating = Integer.parseInt(form.getOrDefault("rating", "0"));
        } catch (NumberFormatException e) {
            rating = 0;
        }

        if (movie.isEmpty() || rating < 1 || rating > 5) {
            sendJson(ex, 400, "{\"success\":false,\"message\":\"Please pick a star rating (1 to 5).\"}");
            return;
        }

        ReviewStore.save(
                form.getOrDefault("name", "Guest"),
                form.getOrDefault("email", ""),
                movie,
                rating,
                form.getOrDefault("matched", ""),
                form.getOrDefault("comment", ""));

        sendJson(ex, 200, "{\"success\":true}");
    }

    // ================= BONUS: LIST ALL REVIEWS =================
    static void handleAllReviews(HttpExchange ex) throws IOException {
        List<String[]> rows = ReviewStore.readAll();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < rows.size(); i++) {
            String[] r = rows.get(i); // [time, name, email, movie, rating, matched, comment]
            if (i > 0) json.append(",");
            json.append("{\"time\":\"").append(esc(r[0]))
                .append("\",\"name\":\"").append(esc(r[1]))   // email is NOT sent back, for privacy
                .append("\",\"movie\":\"").append(esc(r[3]))
                .append("\",\"rating\":").append(r[4])
                .append(",\"matched\":\"").append(esc(r[5]))
                .append("\",\"comment\":\"").append(esc(r[6])).append("\"}");
        }
        json.append("]");
        sendJson(ex, 200, json.toString());
    }

    // ================= FRONTEND FILES =================
    static void handleStaticFile(HttpExchange ex) throws IOException {
        String path = ex.getRequestURI().getPath();
        if (path.equals("/")) path = "/index.html";

        if (path.contains("..")) { sendText(ex, 400, "Bad request"); return; } // safety

        Path file = Paths.get(WEB_FOLDER, path.substring(1));
        if (!Files.exists(file) || Files.isDirectory(file)) { sendText(ex, 404, "Page not found"); return; }

        byte[] bytes = Files.readAllBytes(file);
        ex.getResponseHeaders().set("Content-Type", contentType(path));
        ex.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    // ================= SMALL HELPER METHODS =================

    /** Reads a form body like "name=Ravi&email=r%40x.com" into a map. */
    static Map<String, String> readForm(HttpExchange ex) throws IOException {
        try (InputStream in = ex.getRequestBody()) {
            String body = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            return parseQuery(body);
        }
    }

    /** Turns "a=1&b=2" into {a=1, b=2}. */
    static Map<String, String> parseQuery(String text) {
        Map<String, String> map = new HashMap<>();
        if (text == null || text.isEmpty()) return map;
        for (String pair : text.split("&")) {
            String[] kv = pair.split("=", 2);
            String key = URLDecoder.decode(kv[0], StandardCharsets.UTF_8);
            String value = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";
            map.put(key, value);
        }
        return map;
    }

    static void sendJson(HttpExchange ex, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        ex.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    static void sendText(HttpExchange ex, int status, String text) throws IOException {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        ex.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    static String contentType(String path) {
        if (path.endsWith(".html")) return "text/html; charset=UTF-8";
        if (path.endsWith(".css")) return "text/css; charset=UTF-8";
        if (path.endsWith(".js")) return "application/javascript; charset=UTF-8";
        return "application/octet-stream";
    }

    /** Makes text safe to put inside a JSON string (we build JSON by hand - no library). */
    static String esc(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"':  sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        return sb.toString();
    }
}
