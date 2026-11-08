/**
 * A single play of a song, with the time it happened.
 */
public class Stream {
    private Song song;
    private String timestamp;

    public Stream(Song song, String timestamp) {
        this.song = song;
        this.timestamp = timestamp;
    }

    public Song getSong() {
        return song;
    }

    /**
     * Read by name through the user info table's songName column.
     *
     * @return the title of the song
     */
    public String getSongName() {
        return song.getTitle();
    }

    public String getTimestamp() {
        return timestamp;
    }
}