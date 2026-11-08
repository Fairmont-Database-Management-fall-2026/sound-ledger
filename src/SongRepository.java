import jdbc.DatabaseConnection;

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

    private static final String SELECT_SONGS =
            "SELECT s.title, IFNULL(sa.name, g.name) AS artist, s.genre, s.release, a.name, s.url "
            + "FROM song s "
            + "JOIN artist_has_song ahs ON ahs.song_id = s.song_id "
            + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
            + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id "
            + "LEFT JOIN award a ON a.song_id = s.song_id";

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
        songs.add(new Song("Mock Anthem", "The Placeholders", "Rock", "2024-01-15", "Award 1", "https://example.com/mock-anthem"));
        songs.add(new Song("Offline Blues", "Landen & The Idiots", "Blues", "2023-06-02", "Award 2", "https://example.com/offline-blues"));
        songs.add(new Song("No Connection", "Timeout", "Electronic", "2025-03-30", "Award 3", "https://example.com/no-connection"));
        songs.add(new Song("Localhost Lullaby", "The Placeholders", "Folk", "2022-11-11", "Award 4", "https://example.com/localhost-lullaby"));
        songs.add(new Song("3306 Reasons", "Security Group", "Pop", "2026-02-14", "Award 5", "https://example.com/3306-reasons"));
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
     * @param term     the text to look for
     * @param category the field to search: {@code Title}, {@code Artist}, {@code Genre}, or {@code Release Date}
     * @return matching songs
     * @throws SQLException if the database query fails
     */
    public List<Song> search(String term, String category) throws SQLException {
        if (database.isOffline()) {
            List<Song> matches = new ArrayList<Song>();
            String needle = term == null ? "" : term.toLowerCase();
            if (category.equals("Award")) {
                for (Song song : mockSongs()) {
                    if (!song.getAward().isEmpty() && song.getAward() != null && song.getAward().toLowerCase().contains(needle)) {
                        matches.add(song);
                    }
                }
                return matches;
            }
            for (Song song : mockSongs()) {
                String haystack;
                if (category.equals("Artist"))
                    haystack = song.getArtist();
                else if (category.equals("Genre"))
                    haystack = song.getGenre();
                else if (category.equals("Release Date"))
                    haystack = song.getReleaseDate();
                else
                    haystack = song.getTitle();

                if (haystack != null && haystack.toLowerCase().contains(needle)) {
                    matches.add(song);
                }
            }
            return matches;
        }

        String column;

        if (category.equals("Browse All Awards")) {
            return query(SELECT_SONGS + " WHERE a.name IS NOT NULL");
        }
        if (category.equals("Artist"))
            column = "IFNULL(sa.name, g.name)";
        else if (category.equals("Genre"))
            column = "s.genre";
        else if (category.equals("Release Date"))
            column = "s.release";
        else
            column = "s.title";

        return query(SELECT_SONGS + " WHERE " + column + " LIKE ?", "%" + term + "%");
    }

    /**
     * Runs a song query and maps each row to a {@link Song}.
     *
     * @param sql    the SQL statement, with {@code ?} placeholders for parameters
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
                resultSet.getString("name"),
                resultSet.getString("url")
        );
    }
}



