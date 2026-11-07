package repo;

import jdbc.DatabaseConnection;
import obj.Playlist;
import obj.Song;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Queries for the Playlists page.
 * <p>
 * Matches the schema in {@code Dump.sql}: playlists live in {@code playlist}, their songs in
 * {@code playlist_contains}, and each song's artist is joined the same way as in {@code SongRepository}.
 */
public class PlaylistRepository {

    private static final String COUNT_PLAYLISTS = "SELECT COUNT(*) FROM playlist";

    private static final String SELECT_PLAYLIST_SONGS =
            "SELECT p.playlist_id, p.user_id, p.name, p.created, "
            + "s.title, IFNULL(sa.name, g.name) AS artist, s.genre, s.release, s.url "
            + "FROM (SELECT playlist_id, user_id, name, created FROM playlist ORDER BY playlist_id LIMIT ? OFFSET ?) p "
            + "LEFT JOIN playlist_contains pc ON pc.playlist_id = p.playlist_id "
            + "LEFT JOIN song s ON s.song_id = pc.song_id "
            + "LEFT JOIN artist_has_song ahs ON ahs.song_id = s.song_id "
            + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
            + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id "
            + "ORDER BY p.playlist_id";

    private final DatabaseConnection database;

    /**
     * Creates a repository that reads through the given connection source.
     *
     * @param database the connection provider
     */
    public PlaylistRepository(DatabaseConnection database) {
        this.database = database;
    }

    /**
     * Returns the number of playlists.
     *
     * @return the total playlist count
     * @throws SQLException if the database query fails
     */
    public int getPlaylistCount() throws SQLException {
        try (Connection connection = database.getConnection();
             PreparedStatement statement = connection.prepareStatement(COUNT_PLAYLISTS);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt(1);
        }
    }

    /**
     * Returns one page of playlists with their songs.
     *
     * @param offset how many playlists to skip
     * @param limit  how many playlists to return
     * @return the playlists on the page, in playlist ID order
     * @throws SQLException if the database query fails
     */
    public List<Playlist> getPlaylistPage(int offset, int limit) throws SQLException {
        Map<Integer, Playlist> playlists = new LinkedHashMap<>();

        try (Connection connection = database.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_PLAYLIST_SONGS)) {
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int playlistId = resultSet.getInt("playlist_id");
                    Playlist playlist = playlists.get(playlistId);
                    if (playlist == null) {
                        playlist = new Playlist(resultSet.getString("name"), playlistId,
                                resultSet.getInt("user_id"), resultSet.getString("created"), new ArrayList<>());
                        playlists.put(playlistId, playlist);
                    }

                    String title = resultSet.getString("title");
                    if (title != null) { // empty playlists come back with no song columns
                        playlist.addSong(new Song(title, resultSet.getString("artist"), resultSet.getString("genre"),
                                resultSet.getString("release"), resultSet.getString("url")));
                    }
                }
            }
        }

        return new ArrayList<>(playlists.values());
    }
}
