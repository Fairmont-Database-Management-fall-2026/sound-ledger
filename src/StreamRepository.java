import jdbc.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StreamRepository {

    private final DatabaseConnection database;

    public StreamRepository(DatabaseConnection database) {
        this.database = database;
    }

    // when a user plays a song call this pretty please.
    // logs the stream and adds to the songs running total.
    public void recordStream(int userId, int songId) throws SQLException {
        Connection con = database.getConnection();
        try {
            con.setAutoCommit(false);
            try (PreparedStatement insert = con.prepareStatement(
                    "INSERT INTO stream (user_id, song_id) VALUES (?, ?)");
                 PreparedStatement bump = con.prepareStatement(
                         "UPDATE song SET streams = streams + 1 WHERE song_id = ?")) {
                insert.setInt(1, userId);
                insert.setInt(2, songId);
                insert.executeUpdate();

                bump.setInt(1, songId);
                bump.executeUpdate();

                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } finally {
            con.close();
        }
    }

    // Seths query #1: top ten songs by streams in last month
    public List<RankRow> getTopSongsLastMonth() throws SQLException {
        String sql = "SELECT s.title, "
                + "GROUP_CONCAT(DISTINCT IFNULL(sa.name, g.name) SEPARATOR ', ') AS artist, "
                + "COUNT(DISTINCT st.stream_id) AS plays "
                + "FROM stream st "
                + "JOIN song s ON s.song_id = st.song_id "
                + "JOIN artist_has_song ahs ON ahs.song_id = s.song_id "
                + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
                + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id "
                + "WHERE st.`time` >= NOW() - INTERVAL 1 MONTH "
                + "GROUP BY s.song_id, s.title "
                + "ORDER BY plays DESC, s.title "
                + "LIMIT 10";

        List<RankRow> rows = new ArrayList<RankRow>();
        try (Connection con = database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(new RankRow(rows.size() + 1,
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getLong("plays")));
            }
        }
        return rows;
    }
    // Seths query #2: artists ranked by total streams
    public List<RankRow> getTopArtists() throws SQLException {
        String sql = "SELECT IFNULL(sa.name, g.name) AS artist, COUNT(*) AS plays "
                + "FROM stream st "
                + "JOIN artist_has_song ahs ON ahs.song_id = st.song_id "
                + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
                + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id "
                + "GROUP BY ahs.artist_id, artist "
                + "ORDER BY plays DESC, artist";

        List<RankRow> rows = new ArrayList<RankRow>();
        try (Connection con = database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(new RankRow(rows.size() + 1,
                        null,
                        rs.getString("artist"),
                        rs.getLong("plays")));
            }
        }
        return rows;
    }

    // Peach's query #1: members who streamed a particular song
    public List<RankRow> getMembersWhoStreamedSong() throws SQLException {
        String sql = "SELECT s.title, u.username, COUNT(*) AS plays "
                + "FROM stream st "
                + "JOIN song s ON s.song_id = st.song_id "
                + "JOIN `user` u ON u.user_id = st.user_id "
                + "GROUP BY s.song_id, u.user_id, s.title, u.username "
                + "ORDER BY s.title, plays DESC, u.username";

        List<RankRow> rows = new ArrayList<RankRow>();
        try (Connection con = database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new RankRow(rows.size() + 1,
                            rs.getString("title"),
                            rs.getString("username"),
                            rs.getLong("plays")));
                }
            }
        return rows;
    }

    // Peach's query #2: hourly streaming trend in the past 24 hours for a particular song
    public List<RankRow> getHourlyStreamingTrend() throws SQLException {
        String sql = "SELECT DATE_FORMAT(st.time, '%H:00') AS hour, s.title, COUNT(*) AS plays "
                + "FROM stream st "
                + "JOIN song s ON s.song_id = st.song_id "
                + "WHERE st.time >= NOW() - INTERVAL 1 DAY "
                + "GROUP BY DATE_FORMAT(st.time, '%Y-%m-%d %H'), hour, s.song_id, s.title  "
                + "ORDER BY DATE_FORMAT(st.time, '%Y-%m-%d %H'), plays DESC";

        List<RankRow> rows = new ArrayList<>();
        try (Connection con = database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(RankRow.forHour(rs.getString("hour"), rs.getString("title"), rs.getLong("plays")));
            }
        }
        return rows;
    }

    // query for the artists a member listens to most frequently.
    public List<RankRow> getFavoriteArtists(int userId) throws SQLException {
        String sql = "SELECT IFNULL(sa.name, g.name) AS artist, COUNT(*) AS plays "
                + "FROM stream st "
                + "JOIN artist_has_song ahs ON ahs.song_id = st.song_id "
                + "LEFT JOIN solo_artist sa ON sa.artist_id = ahs.artist_id "
                + "LEFT JOIN `group` g ON g.artist_id = ahs.artist_id "
                + "WHERE st.user_id = ? "
                + "GROUP BY ahs.artist_id, artist "
                + "ORDER BY plays DESC, artist";

        List<RankRow> rows = new ArrayList<>();
        try (Connection con = Main.database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new RankRow(rows.size() + 1,
                            null,
                            rs.getString("artist"),
                            rs.getLong("plays")));
                }
            }
        }
        return rows;
    }
}