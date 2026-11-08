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
     * Connects to the local database and prints its metadata.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        DatabaseConnection database = new DatabaseConnection(DatabaseConnection.Target.LOCAL);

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

