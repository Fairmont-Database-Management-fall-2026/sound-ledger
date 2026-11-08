import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private int id;
    private String name;
    private List<Song> songs;

    public Playlist(int id, String name) {
        this.id = id;
        this.name = name;
        songs = new ArrayList<>();
    }

    public String getName() { return name; }
    public int getID() { return id; }
    public List<Song> getSongs() { return songs; }

    public void addSong(Song song) {
        songs.add(song);
    }
}