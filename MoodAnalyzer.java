import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The "brain" of the app.
 * Each answer gives points to one or more genres. The genre with the most points
 * becomes the user's mood, and we write a friendly description for it.
 */
public class MoodAnalyzer {

    /** What we send back to the mood page. */
    static class MoodResult {
        String genre;
        String emoji;
        String title;
        String description;
        List<String> personalLines = new ArrayList<>();
        String comfort;
        String language;

        String toJson() {
            StringBuilder lines = new StringBuilder("[");
            for (int i = 0; i < personalLines.size(); i++) {
                if (i > 0) lines.append(",");
                lines.append("\"").append(Main.esc(personalLines.get(i))).append("\"");
            }
            lines.append("]");

            return "{\"genre\":\"" + genre + "\""
                    + ",\"emoji\":\"" + emoji + "\""
                    + ",\"title\":\"" + Main.esc(title) + "\""
                    + ",\"description\":\"" + Main.esc(description) + "\""
                    + ",\"personalLines\":" + lines
                    + ",\"comfort\":\"" + Main.esc(comfort) + "\""
                    + ",\"language\":\"" + Main.esc(language) + "\"}";
        }
    }

    static MoodResult analyze(Map<String, String> answers) {
        String vibe = answers.getOrDefault("vibe", "");
        String weekend = answers.getOrDefault("weekend", "");
        String scroll = answers.getOrDefault("scroll", "");
        String company = answers.getOrDefault("company", "");
        String language = answers.getOrDefault("language", "English");

        // Start every genre at 0 points (order matters: first one wins a tie)
        Map<String, Integer> score = new LinkedHashMap<>();
        score.put("Comedy", 0);
        score.put("Action", 0);
        score.put("Drama", 0);
        score.put("Romance", 0);
        score.put("Family", 0);

        // Q1 - current vibe (most important, so 3 points)
        switch (vibe) {
            case "happy":      add(score, "Comedy", 3); break;
            case "stressed":   add(score, "Comedy", 2); add(score, "Family", 1); break;
            case "low":        add(score, "Family", 3); add(score, "Comedy", 1); break;
            case "energetic":  add(score, "Action", 3); break;
            case "thoughtful": add(score, "Drama", 3); break;
            case "love":       add(score, "Romance", 3); break;
        }

        // Q2 - dream weekend plan
        switch (weekend) {
            case "binge":  add(score, "Family", 1); add(score, "Comedy", 1); break;
            case "trip":   add(score, "Action", 2); break;
            case "cafe":   add(score, "Romance", 1); add(score, "Drama", 1); break;
            case "gaming": add(score, "Action", 1); add(score, "Comedy", 1); break;
        }

        // Q3 - what's on their feed
        switch (scroll) {
            case "memes":      add(score, "Comedy", 2); break;
            case "motivation": add(score, "Drama", 2); break;
            case "couple":     add(score, "Romance", 2); break;
            case "crime":      add(score, "Action", 2); break;
        }

        // Q4 - who's watching
        switch (company) {
            case "solo":    add(score, "Drama", 1); break;
            case "squad":   add(score, "Comedy", 1); add(score, "Action", 1); break;
            case "family":  add(score, "Family", 2); break;
            case "partner": add(score, "Romance", 2); break;
        }

        // Find the genre with the highest score
        String bestGenre = "Comedy";
        int bestScore = -1;
        for (Map.Entry<String, Integer> e : score.entrySet()) {
            if (e.getValue() > bestScore) {
                bestScore = e.getValue();
                bestGenre = e.getKey();
            }
        }

        MoodResult r = new MoodResult();
        r.genre = bestGenre;
        r.language = language;
        describeMood(r);
        addPersonalLines(r, vibe, company, language);
        return r;
    }

    static void add(Map<String, Integer> score, String genre, int points) {
        score.put(genre, score.get(genre) + points);
    }

    /** Main title + description for each mood. */
    static void describeMood(MoodResult r) {
        switch (r.genre) {
            case "Comedy":
                r.emoji = "😄";
                r.title = "Sunshine Mode";
                r.description = "You're in a light, playful space right now. Your brain is asking for something easy - "
                        + "no heavy plots, no overthinking, just good laughs and good energy.";
                r.comfort = "Laughing is the cheapest therapy. Go grab some snacks - you've earned it.";
                break;
            case "Action":
                r.emoji = "🔥";
                r.title = "Adrenaline Mode";
                r.description = "You've got energy to burn and you want something that keeps you on the edge of your seat. "
                        + "Big moments, sharp twists, zero boring scenes.";
                r.comfort = "Channel that energy - just maybe don't try the stunts at home.";
                break;
            case "Drama":
                r.emoji = "🌙";
                r.title = "Deep Thinker Mode";
                r.description = "You're in a reflective mood. You want a story that actually means something - "
                        + "the kind of movie you keep thinking about after the credits roll.";
                r.comfort = "Being thoughtful is a strength. A good story might give you the push you're looking for.";
                break;
            case "Romance":
                r.emoji = "💖";
                r.title = "Heart Mode";
                r.description = "Your heart is doing the talking today. You want warmth, chemistry and maybe a scene or two "
                        + "that makes you smile like an idiot at the screen.";
                r.comfort = "Whether you're in love or missing someone, these feelings are what make us human.";
                break;
            default: // Family
                r.emoji = "🧸";
                r.title = "Cozy Comfort Mode";
                r.description = "You deserve a warm hug in movie form. Something gentle and feel-good "
                        + "that reminds you the world is kinder than it seems.";
                r.comfort = "It's okay to slow down. Get comfy - the next two hours are just for you.";
        }
    }

    /** Extra lines that use the user's own answers, so it feels personal. */
    static void addPersonalLines(MoodResult r, String vibe, String company, String language) {
        switch (vibe) {
            case "stressed":
                r.personalLines.add("You said you're stressed - that's completely okay. Deadlines can wait for one movie.");
                break;
            case "low":
                r.personalLines.add("Feeling low happens to everyone. Be kind to yourself today - a good story can be a gentle reset.");
                break;
            case "happy":
                r.personalLines.add("You're already in a good mood - let's keep that streak going.");
                break;
            case "energetic":
                r.personalLines.add("That energy you mentioned? We picked movies that can keep up with it.");
                break;
            case "thoughtful":
                r.personalLines.add("You're in your thinking era - we picked stories with real depth.");
                break;
            case "love":
                r.personalLines.add("Lowkey in love? Your secret is safe with us.");
                break;
        }

        switch (company) {
            case "squad":   r.personalLines.add("Since the squad is joining, these picks work great for a group watch."); break;
            case "family":  r.personalLines.add("Watching with family, so we kept the picks comfortable for everyone."); break;
            case "partner": r.personalLines.add("Watching with someone special - perfect excuse to share the popcorn."); break;
            case "solo":    r.personalLines.add("Solo watch = full volume, no spoilers, no one stealing your snacks."); break;
        }

        r.personalLines.add("All picks are in " + language + " first, sorted by IMDb rating, with 2 bonus gems from other languages.");
    }
}
