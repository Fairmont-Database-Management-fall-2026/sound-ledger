package jdbc;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates JDBC connections to Landen's AWS RDS database or the local database.
 * <p>
 * Credentials are read from a {@code .env} file so they are never committed to source control.
 */
public class DatabaseConnection {

    /** JDBC driver class name, the same one used in the class examples. */
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    /** The database the app connects to, chosen at startup. */
    public enum Target {
        /** Landen's AWS RDS instance, configured by the {@code DB_*} settings. */
        AWS,
        /** A database on this machine, configured by the {@code LOCAL_DB_*} settings. */
        LOCAL
    }

    private final Dotenv dotenv;
    private final Target target;

    /**
     * Loads configuration from {@code .env} (optional) and environment variables.
     *
     * @param target the database to connect to
     */
    public DatabaseConnection(Target target) {
        this.dotenv = Dotenv.configure().ignoreIfMissing().load();
        this.target = target;
    }

    /**
     * Returns the database this connection targets.
     *
     * @return the chosen target
     */
    public Target getTarget() {
        return target;
    }

    /**
     * Returns whether the app runs against mock data instead of the database.
     *
     * @return always {@code false}, since both startup choices use a database
     */
    public boolean isOffline() {
        return false;
    }

    /**
     * Opens a new connection to the MySQL database for the chosen target.
     * The caller is responsible for closing the returned connection.
     *
     * @return an open JDBC connection
     * @throws SQLException if the driver is missing or the connection fails or times out
     */
    public Connection getConnection() throws SQLException {
        String prefix = target == Target.LOCAL ? "LOCAL_" : "";
        String host = require(prefix + "DB_HOST");
        String port = dotenv.get(prefix + "DB_PORT", "3306");
        String name = require(prefix + "DB_NAME");
        String user = require(prefix + "DB_USER");
        String password = require(prefix + "DB_PASSWORD");

        String url = "jdbc:mysql://" + host + ":" + port + "/" + name
                + "?useLegacyDatetimeCode=false&serverTimezone=America/New_York&connectTimeout=5000";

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

