import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Our "database" of movies, kept in a simple Java list.
 * IMDb ratings are approximate (they move a little over time) - check imdb.com
 * before your demo and edit the numbers here if needed.
 */
public class MovieDatabase {

    static final List<Movie> MOVIES = new ArrayList<>();

    static {
        // ---------------- COMEDY (Sunshine Mode) ----------------
        add("The Grand Budapest Hotel", 2014, "English", "Comedy", 8.1, "A hotel concierge and his lobby boy get pulled into a wild, colourful caper.");
        add("Jojo Rabbit", 2019, "English", "Comedy", 7.9, "A boy with a very silly imaginary friend learns what really matters.");
        add("The Hangover", 2009, "English", "Comedy", 7.7, "Three friends wake up after a bachelor party with zero memory and one missing groom.");
        add("3 Idiots", 2009, "Hindi", "Comedy", 8.4, "Three engineering friends, one rebel, and a lot of 'All is well'.");
        add("Hera Pheri", 2000, "Hindi", "Comedy", 8.1, "Three broke men, one wrong phone call, endless chaos.");
        add("Andaz Apna Apna", 1994, "Hindi", "Comedy", 8.0, "Two slackers compete to marry an heiress. Pure cult comedy.");
        add("Ee Nagaraniki Emaindi", 2018, "Telugu", "Comedy", 8.1, "Four friends, one road trip, and a short-film dream.");
        add("Brochevarevarura", 2019, "Telugu", "Comedy", 7.9, "A prank-loving trio stumbles into a real crime story.");
        add("Jathi Ratnalu", 2021, "Telugu", "Comedy", 7.5, "Three clueless village boys land in big-city trouble.");
        add("Panchathanthiram", 2002, "Tamil", "Comedy", 8.1, "Five friends try to hide one small 'mistake' and it gets very big.");
        add("Soodhu Kavvum", 2013, "Tamil", "Comedy", 8.0, "A kidnapping gang with strict 'rules' and terrible luck.");
        add("Oh My Kadavule", 2020, "Tamil", "Comedy", 7.8, "A man gets a second chance at his marriage - from God himself.");

        // ---------------- ACTION / THRILLER (Adrenaline Mode) ----------------
        add("The Dark Knight", 2008, "English", "Action", 9.0, "Batman vs the Joker. Still the benchmark.");
        add("Inception", 2010, "English", "Action", 8.8, "A heist that happens inside dreams. Keep your eyes open.");
        add("Mad Max: Fury Road", 2015, "English", "Action", 8.1, "Two hours of non-stop desert chase.");
        add("Drishyam", 2015, "Hindi", "Action", 8.2, "A father will do anything to protect his family. Brilliant twists.");
        add("Andhadhun", 2018, "Hindi", "Action", 8.2, "A 'blind' pianist witnesses a murder. Nothing is what it seems.");
        add("Kahaani", 2012, "Hindi", "Action", 8.1, "A pregnant woman searches Kolkata for her missing husband.");
        add("Baahubali 2: The Conclusion", 2017, "Telugu", "Action", 8.2, "Why did Kattappa kill Baahubali? The epic answer.");
        add("Kshanam", 2016, "Telugu", "Action", 8.1, "A man searches for his ex's missing daughter - who may not exist.");
        add("RRR", 2022, "Telugu", "Action", 7.8, "Two revolutionaries, one friendship, Naatu Naatu energy.");
        add("Kaithi", 2019, "Tamil", "Action", 8.4, "One night, one ex-convict, one truck full of trouble.");
        add("Ratsasan", 2018, "Tamil", "Action", 8.3, "A cop hunts a serial killer targeting school girls. Edge-of-seat.");
        add("Vikram", 2022, "Tamil", "Action", 8.3, "A black-ops team hunts masked killers. Big mass moments.");

        // ---------------- DRAMA (Deep Thinker Mode) ----------------
        add("The Shawshank Redemption", 1994, "English", "Drama", 9.3, "Hope, friendship and patience inside a prison.");
        add("Forrest Gump", 1994, "English", "Drama", 8.8, "A simple man accidentally lives through all of history.");
        add("Interstellar", 2014, "English", "Drama", 8.7, "A father leaves Earth to save humanity. Science + emotion.");
        add("12th Fail", 2023, "Hindi", "Drama", 8.8, "A real-life story of failing, restarting and cracking UPSC.");
        add("Taare Zameen Par", 2007, "Hindi", "Drama", 8.3, "A teacher sees the talent everyone else missed in a child.");
        add("Dangal", 2016, "Hindi", "Drama", 8.3, "A father trains his daughters into wrestling champions.");
        add("C/o Kancharapalem", 2018, "Telugu", "Drama", 8.7, "Four love stories from one small town, told very honestly.");
        add("Jersey", 2019, "Telugu", "Drama", 8.5, "A failed cricketer returns to the game at 36 for his son.");
        add("Mahanati", 2018, "Telugu", "Drama", 8.4, "The life of legendary actress Savitri.");
        add("Jai Bhim", 2021, "Tamil", "Drama", 8.7, "A lawyer fights for a tribal woman's justice. Based on a true case.");
        add("Soorarai Pottru", 2020, "Tamil", "Drama", 8.6, "A village boy dreams of starting a low-cost airline.");
        add("Asuran", 2019, "Tamil", "Drama", 8.4, "A farmer protects his family in a fight for land and dignity.");

        // ---------------- ROMANCE (Heart Mode) ----------------
        add("La La Land", 2016, "English", "Romance", 8.0, "A musician and an actress chase love and dreams in LA.");
        add("About Time", 2013, "English", "Romance", 7.8, "A man who can time-travel learns to live each day well.");
        add("The Notebook", 2004, "English", "Romance", 7.8, "A love story told across a lifetime.");
        add("Dilwale Dulhania Le Jayenge", 1995, "Hindi", "Romance", 8.0, "Raj and Simran. The classic.");
        add("Jab We Met", 2007, "Hindi", "Romance", 7.9, "A heartbroken man meets the most talkative girl on a train.");
        add("Yeh Jawaani Hai Deewani", 2013, "Hindi", "Romance", 7.2, "Friends, travel, and choosing between dreams and love.");
        add("Sita Ramam", 2022, "Telugu", "Romance", 8.5, "A soldier, a letter, and a love story from the 1960s.");
        add("Pelli Choopulu", 2016, "Telugu", "Romance", 8.2, "A failed arranged-marriage meeting turns into a business plan.");
        add("Ye Maaya Chesave", 2010, "Telugu", "Romance", 7.9, "A film-maker falls for the girl upstairs. Very relatable.");
        add("96", 2018, "Tamil", "Romance", 8.5, "School sweethearts meet again after 22 years. One night.");
        add("Alaipayuthey", 2000, "Tamil", "Romance", 8.3, "A young couple's secret marriage and real-life struggles.");
        add("Vinnaithaandi Varuvaayaa", 2010, "Tamil", "Romance", 8.0, "An aspiring director falls for a girl who isn't sure.");

        // ---------------- FAMILY / FEEL-GOOD (Cozy Comfort Mode) ----------------
        add("Coco", 2017, "English", "Family", 8.4, "A boy who loves music travels to the Land of the Dead.");
        add("Up", 2009, "English", "Family", 8.3, "An old man ties balloons to his house and flies away.");
        add("Inside Out", 2015, "English", "Family", 8.1, "Meet the emotions living inside a young girl's head.");
        add("Chhichhore", 2019, "Hindi", "Family", 8.3, "College friends reunite to give a hopeful message to a son.");
        add("Bajrangi Bhaijaan", 2015, "Hindi", "Family", 8.1, "A kind man helps a lost little girl get back home.");
        add("Queen", 2013, "Hindi", "Family", 8.1, "Dumped before her wedding, she goes on the honeymoon alone.");
        add("Balagam", 2023, "Telugu", "Family", 8.3, "A family reunites after a grandfather's death. Very emotional.");
        add("Seethamma Vakitlo Sirimalle Chettu", 2013, "Telugu", "Family", 7.5, "Two brothers, one big joint family, lots of warmth.");
        add("Ala Vaikunthapurramuloo", 2020, "Telugu", "Family", 7.3, "A man discovers he was swapped at birth. Songs + mass.");
        add("Pasanga", 2009, "Tamil", "Family", 8.3, "School kids, their rivalries and their families.");
        add("Kanaa", 2018, "Tamil", "Family", 8.1, "A farmer's daughter dreams of playing cricket for India.");
        add("Thiruchitrambalam", 2022, "Tamil", "Family", 7.9, "A delivery boy, his grandfather and his best friend.");
    }

    static void add(String title, int year, String language, String genre, double rating, String about) {
        MOVIES.add(new Movie(title, year, language, genre, rating, about));
    }

    /**
     * Returns movies of the given genre in the chosen language (highest IMDb first),
     * plus 2 bonus picks of the same genre from other languages.
     */
    static List<Movie> suggest(String genre, String language) {
        List<Movie> sameLanguage = new ArrayList<>();
        List<Movie> otherLanguages = new ArrayList<>();

        for (Movie m : MOVIES) {
            if (!m.genre.equalsIgnoreCase(genre)) continue;
            if (m.language.equalsIgnoreCase(language)) sameLanguage.add(m);
            else otherLanguages.add(m);
        }

        Comparator<Movie> highestRatingFirst = (a, b) -> Double.compare(b.imdbRating, a.imdbRating);
        sameLanguage.sort(highestRatingFirst);
        otherLanguages.sort(highestRatingFirst);

        List<Movie> result = new ArrayList<>(sameLanguage);
        for (int i = 0; i < 2 && i < otherLanguages.size(); i++) {
            result.add(otherLanguages.get(i));
        }
        return result;
    }
}
