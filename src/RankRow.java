// this is for the ranking that the admin uses for top 10
//is now used in the background for other querys
public class RankRow {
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
 