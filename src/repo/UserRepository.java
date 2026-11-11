package repo;
import jdbc.DatabaseConnection;
import jdbc.SqlScripts;
import obj.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

/**
 * Checks login credentials against and adds accounts to the {@code user} table.
 * <p>
 * There is no role column. A user is an admin if their {@code user_id} appears in the
 * {@code administrator} table.
 */
public class UserRepository {

    private static final String AUTHENTICATE_SQL = SqlScripts.load("app_user_authenticate.sql");
    private static final String USERNAME_EXISTS_SQL = SqlScripts.load("app_user_username_exists.sql");
    private static final String CREATE_USER_SQL = SqlScripts.load("app_user_create.sql");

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
     * Returns the user for an offline test account. The IDs match the seed data in {@code Dump.sql}.
     *
     * @param username the login name
     * @param password the password
     * @return the mock user, or {@code null} for unknown credentials
     */
    private static User mockUser(String username, String password) {
        if (username.equals("admin") && password.equals("admin"))
            return new User(1, true);
        if (username.equals("member") && password.equals("member"))
            return new User(2, false);
        return null;
    }

    /**
     * Authenticates a login and returns the matching user.
     * <p>
     * In offline mode, only {@code admin/admin} and {@code member/member} are accepted.
     *
     * @param username the login name
     * @param password the password
     * @return the user, or {@code null} if the credentials are wrong
     * @throws SQLException if the database query fails
     */
    public User authenticate(String username, String password) throws SQLException {
        if (database.isOffline()) {
            return mockUser(username, password);
        }

        try (Connection connection = database.getConnection();
             PreparedStatement statement = connection.prepareStatement(AUTHENTICATE_SQL)) {
            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                return new User(resultSet.getInt("user_id"), resultSet.getBoolean("is_admin"));
            }
        }
    }

    /**
     * Adds a member account unless the username is already taken.
     *
     * @param name the full name
     * @param email the email address
     * @param address the mailing address
     * @param phone the phone number, or {@code null} if none was given
     * @param username the login name, which must be unused
     * @param password the password
     * @return {@code true} if the account was created, {@code false} if the username is taken
     * @throws SQLException if the database query fails
     */
    public boolean createUser(String name, String email, String address, Long phone,
                              String username, String password) throws SQLException {
        try (Connection connection = database.getConnection()) {
            if (usernameExists(connection, username)) {
                return false;
            }
            try (PreparedStatement statement = connection.prepareStatement(CREATE_USER_SQL)) {
                statement.setString(1, name);
                statement.setString(2, email);
                statement.setString(3, address);
                if (phone == null) {
                    statement.setNull(4, Types.BIGINT);
                } else {
                    statement.setLong(4, phone);
                }
                statement.setString(5, username);
                statement.setString(6, password);
                statement.executeUpdate();
            }
            return true;
        }
    }

    /**
     * Checks whether a username is already used by an account.
     *
     * @param connection an open connection
     * @param username the login name to look for
     * @return {@code true} if an account already uses the username
     * @throws SQLException if the database query fails
     */
    private static boolean usernameExists(Connection connection, String username) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(USERNAME_EXISTS_SQL)) {
            statement.setString(1, username);
            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                return resultSet.getInt(1) == 1;
            }
        }
    }
}


