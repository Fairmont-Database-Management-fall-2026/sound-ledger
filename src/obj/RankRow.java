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
    private final int rank;
    private final String title;
    private final String artist;
    private final String hour;
    private final long streams;


    public RankRow(int rank, String title, String artist, long streams) {
        this(rank, title, artist, null, streams);
    }

    public static RankRow forHour(String hour, String title, long streams) {
        return new RankRow(0, title, null, hour, streams);
    }

    public RankRow(int rank, String title, String artist, String hour, long streams) {
        this.rank = rank;
        this.title = title;
        this.artist = artist;
        this.hour = hour;
        this.streams = streams;
    }

    public int getRank() {
        return rank;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getHour() {
        return hour;
    }

    public long getStreams() {
        return streams;
    }
}
 