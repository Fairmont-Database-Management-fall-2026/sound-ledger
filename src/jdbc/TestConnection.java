package jdbc;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

/**
 * Sanity check that {@code .env} is configured correctly and the database is reachable.
 * <p>
 * Run with {@code mvn compile exec:java}.
 */
public class TestConnection {

    /**
     * Prints offline status, or connects to the database and prints its metadata.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        DatabaseConnection database = new DatabaseConnection();

        if (database.isOffline()) {
            System.out.println("LANDENISAIDIOT=true - offline mode is ON.");
            System.out.println("All AWS/database code is bypassed; the app will use built-in mock data.");
            System.out.println("Log into the GUI with admin/admin or member/member.");
            System.out.println("Set LANDENISAIDIOT=false (or remove it from .env) to use the real RDS database.");
            return;
        }

        Connection connection = null;

        try {
            System.out.println("Connecting to the database...");
            connection = database.getConnection();

            DatabaseMetaData meta = connection.getMetaData();
            System.out.println("Connected!");
            System.out.println("Product: " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
            System.out.println("URL: " + meta.getURL());
            System.out.println("User: " + meta.getUserName());

            connection.close();
        }
        catch (SQLException sqlException) {
            sqlException.printStackTrace();
            System.exit(1);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.exit(1);
        }
    }
}

