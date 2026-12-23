public class Main {
    public static void main(String[] args) {
        Artist rocky = new Artist("A$AP Rocky", "hip-hop", 2011);
        Artist radiohead = new Artist("Radiohead", "alternative rock", 1992);
        System.out.println(rocky);
        System.out.println(radiohead);

        Song dumb = new Song("DON'T BE DUMB / TRIP BABY", rocky, 286);
        Song love = new Song("Love$ick", rocky, 192);
        Song surprises = new Song("No Surprises (Remastered)", radiohead, 228);
        Song jigsaw = new Song("Jigsaw Falling Into Place", radiohead, 249);
        Song albina = new Song("Albina", null, 0);

        Artist badArtist = new Artist(null, " ", 2027);
        Song badSong = new Song(" ", null, -1);
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);

        Playlist csgo = new Playlist("csgo", 4);
        Playlist matematika = new Playlist("matematika", 5);
        csgo.add(dumb);
        csgo.add(love);
        csgo.add(jigsaw);
        matematika.add(surprises);
        matematika.add(jigsaw);
        matematika.add(albina);

        csgo.playAll();
        matematika.playAll();
        matematika.playAll();
        jigsaw.like();
        jigsaw.like();
        surprises.like();

        System.out.println();
        csgo.printReport();
        matematika.printReport();
        System.out.println("Same Jigsaw object: " + (csgo.get(2) == matematika.get(1)));
        System.out.println("Jigsaw plays in csgo: " + csgo.get(2).getPlays());
        System.out.println("Jigsaw plays in matematika: " + matematika.get(1).getPlays());
        System.out.println("Most played: " + csgo.mostPlayed());

        System.out.println();
        System.out.println("Moved Jigsaw up: " + csgo.moveUp(2));
        csgo.printReport();
        System.out.println("Removed from csgo: " + csgo.remove(1).getTitle());
        csgo.printReport();
        System.out.println("Still in matematika: " + matematika.get(1).getTitle());

        Song[] copy = matematika.getSongs();
        copy[1] = null;
        System.out.println("Copy at index 1: " + copy[1]);
        System.out.println("Original at index 1: " + matematika.get(1).getTitle());
    }
}
