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

    public String getSongName() {
        return song.getTitle();
    }

    public String getTimestamp() {
        return timestamp;
    }
}