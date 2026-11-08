import jdbc.DatabaseConnection;
import javafx.scene.Scene;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Checks login credentials against the {@code user} table.
 * <p>
 * There is no role column. A user is an admin if their {@code user_id} appears in the
 * {@code administrator} table.
 */
public class UserRepository {
    public static int user_id;

    /**
     * Authenticates a login and determines its role.
     * <p>
     * In offline mode, only {@code admin/admin} and {@code member/member} are accepted.
     *
     * @param username the login name
     * @param password the password
     * @return {@code "admin"}, {@code "member"}, or {@code null} if the credentials are wrong
     * @throws SQLException if the database query fails
     */
    public static String authenticate(String username, String password) throws SQLException {
        // Login query
        String AUTHENTICATE_SQL = "SELECT u.user_id, a.user_id IS NOT NULL AS is_admin " +
                                  "FROM user u LEFT JOIN administrator a ON a.user_id = u.user_id " +
                                  "WHERE u.username = ? AND u.password = ?";

        // Sets up and executes login query
        try (Connection connection = Main.database.getConnection();
             PreparedStatement statement = connection.prepareStatement(AUTHENTICATE_SQL)) {
            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                // Failed login
                if (!resultSet.next())
                    return null;

                // Successful login
                user_id = resultSet.getInt("user_id");
                return resultSet.getBoolean("is_admin") ? "admin" : "member";
            }
        }
    }
}


