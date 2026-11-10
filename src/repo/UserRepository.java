package repo;
import jdbc.DatabaseConnection;
import jdbc.SqlScripts;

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

    private static final String AUTHENTICATE_SQL = SqlScripts.load("app_user_authenticate.sql");

    private final DatabaseConnection database;

    /**
     * Creates a repository that reads through the given connection source.
     *
     * @param database the connection provider
     */
    public UserRepository(DatabaseConnection database) {
        this.database = database;
    }

    /**
     * Returns the role for an offline test account.
     *
     * @param username the login name
     * @param password the password
     * @return {@code "admin"}, {@code "member"}, or {@code null} for unknown credentials
     */
    private static String mockRole(String username, String password) {
        if (username.equals("admin") && password.equals("admin"))
            return "admin";
        if (username.equals("member") && password.equals("member"))
            return "member";
        return null;
    }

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
    public String authenticate(String username, String password) throws SQLException {
        if (database.isOffline()) {
            return mockRole(username, password);
        }

        try (Connection connection = database.getConnection();
             PreparedStatement statement = connection.prepareStatement(AUTHENTICATE_SQL)) {
            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                return resultSet.getBoolean("is_admin") ? "admin" : "member";
            }
        }
    }
}


