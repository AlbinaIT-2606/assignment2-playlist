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
