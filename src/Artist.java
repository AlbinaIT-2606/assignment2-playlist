public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        if (name == null || name.isBlank()) {
            name = "Unknown artist";
        }
        if (genre == null || genre.isBlank()) {
            genre = "other";
        }
        if (debutYear < 1900 || debutYear > 2026) {
            debutYear = 0;
        }
        this.name = name;
        this.genre = genre;
        this.debutYear = debutYear;
    }