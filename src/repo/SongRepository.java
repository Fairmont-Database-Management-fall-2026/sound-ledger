package repo;
import jdbc.DatabaseConnection;
import jdbc.SqlScripts;
import obj.Song;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Queries for the Browse Collection page.
 * <p>
 * Matches the schema in {@code Dump.sql}: songs live in {@code song}, and an artist's name comes
 * from either {@code solo_artist} or {@code group}, joined through {@code artist_has_song}.
 */
public class SongRepository {

    private static final String SELECT_SONGS = SqlScripts.load("app_songs_browse.sql");

    private final DatabaseConnection database;

    /**
     * Creates a repository that reads through the given connection source.
     *
     * @param database the connection provider
     */
    public SongRepository(DatabaseConnection database) {
        this.database = database;
    }

    /**
     * Returns a fixed catalog used in offline mode so the GUI can be tested without the database.
     *
     * @return mock songs
     */
    private static List<Song> mockSongs() {
        List<Song> songs = new ArrayList<Song>();
        songs.add(new Song("Mock Anthem", "The Placeholders", "Rock", "2024-01-15", "https://example.com/mock-anthem"));
        songs.add(new Song("Offline Blues", "Landen & The Idiots", "Blues", "2023-06-02", "https://example.com/offline-blues"));
        songs.add(new Song("No Connection", "Timeout", "Electronic", "2025-03-30", "https://example.com/no-connection"));
        songs.add(new Song("Localhost Lullaby", "The Placeholders", "Folk", "2022-11-11", "https://example.com/localhost-lullaby"));
        songs.add(new Song("3306 Reasons", "Security Group", "Pop", "2026-02-14", "https://example.com/3306-reasons"));
        return songs;
    }

    /**
     * Returns every song in the collection.
     *
     * @return all songs, or mock songs in offline mode
     * @throws SQLException if the database query fails
     */
    public List<Song> getAllSongs() throws SQLException {
        if (database.isOffline()) {
            return mockSongs();
        }

        return query(SELECT_SONGS);
    }

    /**
     * Searches songs by a partial match on the chosen field.
     *
     * @param term the text to look for
     * @param category the field to search: {@code Title}, {@code Artist}, {@code Genre}, or {@code Release Date}
     * @return matching songs
     * @throws SQLException if the database query fails
     */
    public List<Song> search(String term, String category) throws SQLException {
        if (database.isOffline()) {
            return searchMock(term, category);
        }

        return query(SELECT_SONGS + " WHERE " + columnFor(category) + " LIKE ?", "%" + term + "%");
    }

    /**
     * Searches the offline catalog with the same partial match used by the database query.
     *
     * @param term the text to look for
     * @param category the field to search
     * @return matching mock songs
     */
    private static List<Song> searchMock(String term, String category) {
        List<Song> matches = new ArrayList<Song>();
        String needle = term == null ? "" : term.toLowerCase();
        for (Song song : mockSongs()) {
            String haystack = fieldOf(song, category);
            if (haystack != null && haystack.toLowerCase().contains(needle)) {
                matches.add(song);
            }
        }
        return matches;
    }

    /**
     * Returns the song field that a search category refers to.
     *
     * @param song the song to read from
     * @param category the search category
     * @return the matching field value
     */
    private static String fieldOf(Song song, String category) {
        if (category.equals("Artist"))
            return song.getArtist();
        if (category.equals("Genre"))
            return song.getGenre();
        if (category.equals("Release Date"))
            return song.getReleaseDate();
        return song.getTitle();
    }

    /**
     * Returns the SQL column that a search category refers to.
     *
     * @param category the search category
     * @return the column expression used in the WHERE clause
     */
    private static String columnFor(String category) {
        if (category.equals("Artist"))
            return "IFNULL(sa.name, g.name)";
        if (category.equals("Genre"))
            return "s.genre";
        if (category.equals("Release Date"))
            return "s.release";
        return "s.title";
    }

    /**
     * Runs a song query and maps each row to a {@link Song}.
     *
     * @param sql the SQL statement, with {@code ?} placeholders for parameters
     * @param params values bound to the placeholders in order
     * @return the mapped songs
     * @throws SQLException if the database query fails
     */
    private List<Song> query(String sql, String... params) throws SQLException {
        List<Song> songs = new ArrayList<>();

        try (Connection connection = database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                statement.setString(i + 1, params[i]);
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    songs.add(readSong(resultSet));
                }
            }
        }

        return songs;
    }

    /**
     * Maps the current row of a result set to a {@link Song}.
     *
     * @param resultSet a result set positioned on a row
     * @return the song for that row
     * @throws SQLException if a column cannot be read
     */
    private static Song readSong(ResultSet resultSet) throws SQLException {
        return new Song(
                resultSet.getString("title"),
                resultSet.getString("artist"),
                resultSet.getString("genre"),
                resultSet.getString("release"),
                resultSet.getString("url")
        );
    }
}



