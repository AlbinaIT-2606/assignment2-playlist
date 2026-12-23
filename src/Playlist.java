public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            name = "New playlist";
        }
        if (capacity < 1) {
            capacity = 1;
        }
        if (capacity > 100) {
            capacity = 100;
        }
        this.name = name;
        songs = new Song[capacity];
        count = 0;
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
        if (s == null || count == songs.length) {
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
        Song removed = get(index);
        if (removed == null) {
            return null;
        }
        for (int i = index + 1; i < count; i++) {
            songs[i - 1] = songs[i];
        }
        count--;
        songs[count] = null;
        return removed;
    }

    public boolean moveUp(int index) {
        if (index <= 0 || index >= count) {
            return false;
        }
        Song previous = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = previous;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += songs[i].getSeconds();
        }
        return total;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        int best = 0;
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > songs[best].getPlays()) {
                best = i;
            }
        }
        return songs[best];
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
        int rest = total % 60;
        String time = total / 60 + ":" + (rest < 10 ? "0" : "") + rest;
        return name + " | " + count + " / " + getCapacity() + " | " + time;
    }

    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }
}
