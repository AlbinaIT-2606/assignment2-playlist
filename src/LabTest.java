public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String message) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + message);
        } else {
            failed++;
            System.out.println("FAIL: " + message);
        }
    }

    public static void main(String[] args) {
        Artist band = new Artist("Radiohead", "alternative rock", 1992);
        Song a = new Song("No Surprises (Remastered)", band, 228);
        Song b = new Song("Jigsaw Falling Into Place", band, 249);
        Song c = new Song("Jigsaw Falling Into Place", band, 249);
        Playlist list = new Playlist("matematika", 4);
        Playlist other = new Playlist("csgo", 1);

        System.out.println("Normal cases");
        check(band.isActiveIn(1992) && !band.isActiveIn(1991), "Debut year");
        check(b.getArtist() == band && b.duration().equals("4:09"), "Artist and time");
        check(list.add(a) && list.add(b) && list.add(c), "Different objects with equal titles");
        check(list.totalSeconds() == 726, "Total time");
        other.add(b);
        list.playAll();
        check(list.mostPlayed() == a && a.getPlays() == 1, "First on a tie");
        other.playAll();
        check(b.getPlays() == 2 && list.mostPlayed() == b, "Shared song leads");
        check(b.like() && b.likeRate() == 0.5, "One like for two plays");
        check(list.moveUp(1) && list.get(0) == b && list.get(1) == a, "Move up");
        check(list.remove(1) == a && list.get(1) == c && list.getCount() == 2, "Remove and shift");

        Song[] copy = list.getSongs();
        check(copy.length == 2 && copy[0] == b && copy[1] == c, "Same songs in the copy");
        copy[0] = null;
        check(list.get(0) == b, "Copy protects the original order");

        System.out.println("Boundary cases");
        check(new Artist("A", "pop", 1900).getDebutYear() == 1900
                && new Artist("B", "pop", 2026).getDebutYear() == 2026, "Year limits");
        check(new Song("Min", band, 1).duration().equals("0:01")
                && new Song("Max", band, 3600).duration().equals("60:00"), "Duration limits");
        Playlist empty = new Playlist("Empty", 0);
        check(empty.getCapacity() == 1 && new Playlist("Big", 101).getCapacity() == 100,
                "Capacity limits");
        check(empty.mostPlayed() == null && empty.totalSeconds() == 0
                && empty.getSongs().length == 0, "Empty playlist");
        check(!other.add(a) && other.getCount() == 1, "Full playlist");
        check(b.like() && !b.like() && b.getLikes() == 2, "Likes cannot exceed plays");

        System.out.println("Invalid cases");
        Artist bad = new Artist(" ", null, 1899);
        check(bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2026)
                && new Artist("A", "pop", 2027).getDebutYear() == 0, "Invalid artist");
        Song invalid = new Song(null, null, 3601);
        check(invalid.getTitle().equals("Untitled") && invalid.duration().equals("-:--")
                && invalid.getArtist().getName().equals("Unknown artist"), "Invalid song");
        check(!invalid.like() && invalid.likeRate() == 0.0, "No plays");
        check(new Playlist(" ", 3).getName().equals("New playlist"), "Blank name");
        check(!list.add(null) && !list.add(b) && list.getCount() == 2, "Null or duplicate");
        check(list.get(-1) == null && list.remove(2) == null && !list.moveUp(0)
                && !list.moveUp(2) && list.get(0) == b && list.get(1) == c, "Invalid indexes");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
