package obj;

/**
 * Represents a row in the ranking table, typically used for top 10 charts.
 */
public class RankRow {
    /**
     * Constructs a new RankRow with the specified attributes.
     *
     * @param rank the rank of the song
     * @param title the title of the song
     * @param artist the artist of the song
     * @param streams the number of streams the song has
     */
    public RankRow(int rank, String title, String artist, long streams) {
        this.rank = rank;
        this.title = title;
        this.artist = artist;
        this.streams = streams;
    }

    private final int rank;
    private final String title;
    private final String artist;
    private final long streams;


    public int getRank() {
        return rank;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public long getStreams() {
        return streams;
    }
}
 