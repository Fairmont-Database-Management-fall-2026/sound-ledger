/**
 * A track in the song catalog.
 */
public class Song {
    private String title;
    private String artist;
    private String genre;
    private String releaseDate;
    private String hyperLink;
    private String award;

    public Song(String title, String artist, String genre, String releaseDate, String award, String hyperLink) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.award = award;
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

    public String getAward() {
        return award;
    }

    public String getHyperLink() {
        return hyperLink;
    }
}