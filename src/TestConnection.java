import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

// Just a quick sanity check that .env is set up right and the DB is reachable.
// Run with: mvn compile exec:java
public class TestConnection {

    public static void main(String[] args) {
        if (DatabaseConnection.landenisaidiot()) {
            System.out.println("LANDENISAIDIOT=true - offline mode is ON.");
            System.out.println("All AWS/database code is bypassed; the app will use built-in mock data.");
            System.out.println("Log into the GUI with admin/admin or member/member.");
            System.out.println("Set LANDENISAIDIOT=false (or remove it from .env) to use the real RDS database.");
            return;
        }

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

