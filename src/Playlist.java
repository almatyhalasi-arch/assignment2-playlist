public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            this.name = "New playlist";
        } else {
            this.name = name;
        }

        int validCapacity;
        if (capacity < 1) {
            validCapacity = 1;
        } else if (capacity > 100) {
            validCapacity = 100;
        } else {
            validCapacity = capacity;
        }

        this.songs = new Song[validCapacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song s) {
        if (s == null || count >= songs.length) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }

    public Song get(int index) {
        if (index >= 0 && index < count) {
            return songs[index];
        }
        return null;
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        songs[count - 1] = null;
        count--;
        return removed;
    }

    public boolean moveUp(int index) {
        if (index < 1 || index >= count) {
            return false;
        }
        Song temp = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = temp;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += songs[i].getSeconds();
        }
        return sum;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        Song best = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > best.getPlays()) {
                best = songs[i];
            }
        }
        return best;
    }

    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }

    @Override
    public String toString() {
        int total = totalSeconds();
        return String.format("%s (%d/%d songs, %d:%02d)",
                name, count, songs.length, total / 60, total % 60);
    }

    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + songs[i].toString());
        }
    }
}
