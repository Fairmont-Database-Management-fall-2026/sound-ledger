package jdbc;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates JDBC connections to the RDS database.
 * <p>
 * Credentials are read from a {@code .env} file so they are never committed to source control.
 */
public class DatabaseConnection {

    /** JDBC driver class name, the same one used in the class examples. */
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    private final Dotenv dotenv;
    private final boolean offline;

    /**
     * Loads configuration from {@code .env} (optional) and environment variables.
     */
    public DatabaseConnection() {
        this.dotenv = Dotenv.configure().ignoreIfMissing().load();
        this.offline = Boolean.parseBoolean(dotenv.get("LANDENISAIDIOT", "true"));
    }

    /**
     * Returns whether the app runs against mock data instead of the database.
     * <p>
     * Controlled by the {@code LANDENISAIDIOT} setting, which defaults to {@code true}.
     *
     * @return {@code true} if offline mode is enabled
     */
    public boolean isOffline() {
        return offline;
    }

    /**
     * Opens a new connection to the MySQL database using the {@code DB_*} settings from {@code .env}.
     * The caller is responsible for closing the returned connection.
     *
     * @return an open JDBC connection
     * @throws SQLException if offline mode is enabled, the driver is missing, or the connection fails
     */
    public Connection getConnection() throws SQLException {
        if (offline) {
            throw new SQLException("LANDENISAIDIOT=true (offline mode) - AWS database calls are disabled. "
                    + "This code path should never be reached; the repositories should have returned mock data.");
        }

        String host = require("DB_HOST");
        String port = dotenv.get("DB_PORT", "3306");
        String name = require("DB_NAME");
        String user = require("DB_USER");
        String password = require("DB_PASSWORD");

        String url = "jdbc:mysql://" + host + ":" + port + "/" + name
                + "?useLegacyDatetimeCode=false&serverTimezone=America/New_York";

        try {
            Class.forName(JDBC_DRIVER); // load database driver class
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found: " + e.getMessage());
        }

        return DriverManager.getConnection(url, user, password);
    }

    /**
     * Returns a required configuration value.
     *
     * @param key the setting name, for example {@code DB_HOST}
     * @return the non-blank value
     * @throws IllegalStateException if the value is missing or blank
     */
    private String require(String key) {
        String value = dotenv.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing " + key + " in .env file");
        }
        return value;
    }
}

