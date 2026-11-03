import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

// Just a quick sanity check that .env is set up right and the DB is reachable.
// Run with: mvn compile exec:java
public class TestConnection {

    public static void main(String[] args) {
        Connection connection = null;

        try {
            System.out.println("Connecting to the database...");
            connection = DatabaseConnection.getConnection();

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

