import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// Checks a username/password against the `user` table and figures out if
// they're an admin by checking the `administrator` table (there's no role
// column - a user is an admin if their user_id shows up there).
public class UserRepository {

    // returns "admin", "member", or null if the login is wrong
    public static String authenticate(String username, String password) throws SQLException {
        // Offline mode: no AWS. Log in with admin/admin or member/member.
        if (DatabaseConnection.landenisaidiot()) {
            if (username.equals("admin") && password.equals("admin"))
                return "admin";
            if (username.equals("member") && password.equals("member"))
                return "member";
            return null;
        }

        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement pstatement = null;
        ResultSet resultSet = null;
        String role = null;

        try {
            String sql = "SELECT a.user_id IS NOT NULL AS is_admin "
                    + "FROM user u "
                    + "LEFT JOIN administrator a ON a.user_id = u.user_id "
                    + "WHERE u.username = ? AND u.password = ?";

            pstatement = connection.prepareStatement(sql);
            pstatement.clearParameters();
            pstatement.setString(1, username);
            pstatement.setString(2, password);

            resultSet = pstatement.executeQuery();

            if (resultSet.next()) {
                if (resultSet.getBoolean("is_admin"))
                    role = "admin";
                else
                    role = "member";
            }
        }
        finally {
            if (resultSet != null) resultSet.close();
            if (pstatement != null) pstatement.close();
            connection.close();
        }

        return role;
    }
}


