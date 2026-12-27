# MovieMood – Mood-Based Movie Suggester (Java)

A small web app: the user logs in, answers 5 fun questions, sees a description of their mood,
gets movie suggestions sorted by IMDb rating, and leaves a review after watching.

**No external libraries.** The backend uses only the JDK's built-in web server
(`com.sun.net.httpserver`). The frontend is plain HTML, CSS and JavaScript.

## How to run

You need **JDK 11 or newer** (check with `java -version`).

```
cd MovieMood
javac *.java
java Main
```

Open **http://localhost:8080** in your browser.
Run the commands from inside the `MovieMood` folder, so the app can find the `web` folder.

## Project structure

```
MovieMood/
├── Main.java           → starts the server, handles all /api/... requests
├── MoodAnalyzer.java   → turns the 5 answers into a mood (points system)
├── MovieDatabase.java  → list of 60 movies + logic to pick & sort them
├── Movie.java          → model class for one movie
├── ReviewStore.java    → saves reviews to reviews.txt (no database needed)
└── web/
    ├── index.html      → Page 1: Login
    ├── questions.html  → Page 2: 5 questions
    ├── mood.html       → Page 3: Mood review
    ├── movies.html     → Page 4: Movie suggestions
    ├── review.html     → Page 5: Review after watching
    ├── reviews.html    → Bonus: all users' reviews
    ├── style.css       → design for all pages
    └── app.js          → small shared helper functions
```

## How it works (request flow)

| Page | Frontend calls | Java method | What happens |
|---|---|---|---|
| Login | `POST /api/login` | `Main.handleLogin` | Checks the email looks like `x@y`. Any email works. |
| Questions | `POST /api/mood` | `MoodAnalyzer.analyze` | Each answer adds points to genres. The top genre = mood. |
| Mood | (uses the result above) | – | Shows mood title, description and personal lines. |
| Movies | `GET /api/movies` | `MovieDatabase.suggest` | Filters by genre + language, sorts by IMDb rating. |
| Review | `POST /api/saveReview` | `ReviewStore.save` | Appends a line to `reviews.txt`. |

### Mood → genre mapping

| Mood | Genre |
|---|---|
| 😄 Sunshine Mode | Comedy |
| 🔥 Adrenaline Mode | Action / Thriller |
| 🌙 Deep Thinker Mode | Drama |
| 💖 Heart Mode | Romance |
| 🧸 Cozy Comfort Mode | Family / Feel-good |

Question 1 (current vibe) gives 3 points, the others give 1 or 2 points, so how the user feels
right now matters most.

## Notes

- IMDb ratings in `MovieDatabase.java` are approximate (they change slightly over time).
  Check them on imdb.com before your demo and update the numbers if needed.
- To add a movie, add one `add(...)` line in `MovieDatabase.java`.
- To change the port, edit `PORT` in `Main.java`.

## Future scope (good for your presentation)

- Fetch live ratings from an online movie API (e.g. OMDb or TMDB)
- Store users and reviews in a real database (MySQL)
- Use review data to improve suggestions ("users in Heart Mode loved Sita Ramam")
- Add OTT platform links (where to watch)
