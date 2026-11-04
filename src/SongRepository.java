import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Queries for the Browse Collection page.
// Matches the real schema from Dump.sql: songs live in `song`, and an artist's
// name comes from either `solo_artist` or `group` depending on which one the
// artist_id shows up in, joined through `artist_has_song`.
public class SongRepository {

    // Fake catalog used when LANDENISAIDIOT=true so the GUI can be tested
    // without reaching the AWS database.
    private static List<Song> mockSongs() {
        List<Song> songs = new ArrayList<Song>();
        songs.add(new Song("Mock Anthem", "The Placeholders", "Rock", "2024-01-15", "https://example.com/mock-anthem"));
        songs.add(new Song("Offline Blues", "Landen & The Idiots", "Blues", "2023-06-02", "https://example.com/offline-blues"));
        songs.add(new Song("No Connection", "Timeout", "Electronic", "2025-03-30", "https://example.com/no-connection"));
        songs.add(new Song("Localhost Lullaby", "The Placeholders", "Folk", "2022-11-11", "https://example.com/localhost-lullaby"));
        songs.add(new Song("3306 Reasons", "Security Group", "Pop", "2026-02-14", "https://example.com/3306-reasons"));
        return songs;
    }

    public static List<Song> getAllSongs() throws SQLException {
        if (DatabaseConnection.landenisaidiot()) {
            return mockSongs();
        }

        List<Song> songs = new ArrayList<Song>();

        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement pstatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "SELECT s.title, IFNULL(sa.name, g.name) AS artist, s.genre, s.release, s.url "
                    + "FROM song s "
                    + "JOIN artist_has_song ahs ON ahs.song_id = s.song_id "
                    + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
                    + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id";

            pstatement = connection.prepareStatement(sql);
            resultSet = pstatement.executeQuery();

            while (resultSet.next()) {
                songs.add(readSong(resultSet));
            }
        }
        finally {
            if (resultSet != null) resultSet.close();
            if (pstatement != null) pstatement.close();
            connection.close();
        }

        return songs;
    }

    // category is whatever's picked in the search dropdown (Title, Artist, Genre, Release Date)
    public static List<Song> search(String term, String category) throws SQLException {
        if (DatabaseConnection.landenisaidiot()) {
            List<Song> matches = new ArrayList<Song>();
            String needle = term == null ? "" : term.toLowerCase();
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
        if (category.equals("Artist"))
            column = "IFNULL(sa.name, g.name)";
        else if (category.equals("Genre"))
            column = "s.genre";
        else if (category.equals("Release Date"))
            column = "s.release";
        else
            column = "s.title";

        List<Song> songs = new ArrayList<Song>();

        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement pstatement = null;
        ResultSet resultSet = null;

        try {
            String sql = "SELECT s.title, IFNULL(sa.name, g.name) AS artist, s.genre, s.release, s.url "
                    + "FROM song s "
                    + "JOIN artist_has_song ahs ON ahs.song_id = s.song_id "
                    + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
                    + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id "
                    + "WHERE " + column + " LIKE ?";

            pstatement = connection.prepareStatement(sql);
            pstatement.clearParameters();
            pstatement.setString(1, "%" + term + "%");

            resultSet = pstatement.executeQuery();

            while (resultSet.next()) {
                songs.add(readSong(resultSet));
            }
        }
        finally {
            if (resultSet != null) resultSet.close();
            if (pstatement != null) pstatement.close();
            connection.close();
        }

        return songs;
    }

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



