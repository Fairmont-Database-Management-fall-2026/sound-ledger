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

    public static List<Song> getAllSongs() throws SQLException {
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



