// this is for the ranking that the admin uses for top 10
//can be used in the background for other querys
public class RankRow {
    private final int rank;
    private final String title;
    private final String artist;
    private final long streams;

    public RankRow(int rank, String title, String artist, long streams) {
        this.rank = rank;
        this.title = title;
        this.artist = artist;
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

    public long getStreams() {
        return streams;
    }
}
 