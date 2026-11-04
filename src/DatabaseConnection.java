import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Opens the connection to the RDS database.
// Credentials come from .env so we're not committing passwords to github.
public class DatabaseConnection {

    // JDBC driver name - same one used in the class examples
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    private static Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    // Set LANDENISAIDIOT=true in .env (or as an env var) to skip AWS entirely
    // and run the app against built-in mock data. Named in honor of the RDS
    // instance being unreachable the week before the demo.
    public static boolean landenisaidiot() {
        return Boolean.parseBoolean(dotenv.get("LANDENISAIDIOT", "true"));
    }

    public static Connection getConnection() throws SQLException {
        if (landenisaidiot()) {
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

        Connection connection;

        try {
            Class.forName(JDBC_DRIVER); // load database driver class
            connection = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found: " + e.getMessage());
        }

        return connection;
    }

    // throws if a required .env value is missing so we get a clear error instead of a null pointer somewhere else
    private static String require(String key) {
        String value = dotenv.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing " + key + " in .env file");
        }
        return value;
    }
}

