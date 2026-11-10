package obj;

/**
 * Represents a song in the music catalog.
 */
public class Song {
    private String title;
    private String artist;
    private String genre;
    private String releaseDate;
    private String hyperLink;

    /**
     * Constructs a new Song with the specified attributes.
     *
     * @param title the title of the song
     * @param artist the artist of the song
     * @param genre the genre of the song
     * @param releaseDate the release date of the song
     * @param hyperLink the hyperlink to the song
     */
    public Song(String title, String artist, String genre, String releaseDate, String hyperLink) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.hyperLink = hyperLink;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public String getHyperLink() {
        return hyperLink;
    }
}