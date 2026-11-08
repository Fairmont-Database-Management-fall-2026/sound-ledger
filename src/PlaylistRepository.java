import java.sql.*;
import java.util.ArrayList;

public class PlaylistRepository {
    public static ArrayList<Playlist> getPlaylists() {
        // Setup playlists and queries
        ArrayList<Playlist> lists = new ArrayList<>();
        String playlists = "SELECT playlist_id, name FROM playlist WHERE user_id=" + UserRepository.user_id;
        String songs = "SELECT playlist_id, title, IFNULL(sa.name, g.name) AS artist, genre, `release`, url " +
                       "FROM playlist_contains pc JOIN song ON pc.song_id = song.song_id " +
                       "JOIN artist_has_song ahs ON ahs.song_id = song.song_id " +
                       "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id " +
                       "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id";

        // Initialize Playlists
        try (Connection connection = Main.database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(playlists)) {
            while (result.next())
                lists.add(new Playlist(result.getInt("playlist_id"), result.getString("name")));
        } catch (SQLException e) {}

        // Add songs to Playlists
        if (lists.size() > 0) {
            try (Connection connection = Main.database.getConnection();
                 Statement stmt = connection.createStatement();
                 ResultSet set = stmt.executeQuery(songs)) {
                while (set.next())
                    for (Playlist list : lists)
                        if (list.getID() == set.getInt("playlist_id"))
                            list.addSong(new Song(set.getString("title"), set.getString("artist"), set.getString("genre"),
                                                  set.getString("release"), "", set.getString("url")));
            } catch (SQLException e) { System.out.println(e.getStackTrace()); }
        }

        return lists;
    }
}