public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        if (name == null || name.isBlank()) {
            this.name = "Unknown artist";
        } else {
            this.name = name;
        }

        if (genre == null || genre.isBlank()) {
            this.genre = "other";
        } else {
            this.genre = genre;
        }

        if (debutYear >= 1900 && debutYear <= 2026) {
            this.debutYear = debutYear;
        } else {
            this.debutYear = 0;
        }
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getDebutYear() {
        return debutYear;
    }

    public boolean isActiveIn(int year) {
        return debutYear != 0 && year >= debutYear;
    }

    @Override
    public String toString() {
        if (debutYear != 0) {
            return name + " (" + genre + ", since " + debutYear + ")";
        }
        return name + " (" + genre + ")";
    }
}
