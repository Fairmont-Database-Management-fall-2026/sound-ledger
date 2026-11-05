import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String name;
    private int id;
    private int creatorId;
    private String dateCreated;
    private List<Song> songs;

    public Playlist(String name, int id, int creatorId, String dateCreated, List<Song> songs) {
        this.name = name;
        this.id = id;
        this.creatorId = creatorId;
        this.dateCreated = dateCreated;
        this.songs = songs != null ? songs : new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getCreatorId() {
        return creatorId;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void addSong(Song song) {
        songs.add(song);
    }
}