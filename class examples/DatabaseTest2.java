//package test;
// DatabaseTest2.java
// Example of prepared statement

import java.sql.*;

public class DatabaseTest2
{
   // JDBC driver name and database URL - for MySQL
   static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
   static final String DATABASE_URL = "jdbc:mysql://localhost:3306/comp_4410?useLegacyDatetimeCode=false&serverTimezone=America/New_York";

   // launch the application
   public static void main ( String args[] )
   {
      Connection connection = null; // manages connection
      PreparedStatement pstatement = null;   // query statement

      // connect to database and query database
      try 
      {
         Class.forName( JDBC_DRIVER ); // load database driver class

         // establish connection to database
         // replace the 2nd parameter with your DB user id
         // replace the 3rd parameter with your DB pwd
         connection = DriverManager.getConnection( DATABASE_URL, "root", "mhossain" );

         // prepare Statement for querying database
         pstatement = connection.prepareStatement( "SELECT S.ID, S.name FROM student S WHERE S.dept_name = ? AND S.tot_cred >= ?" );

         String dept = "Physics";
         int minCredit = 50;

         // instantiate parameters
         pstatement.clearParameters();
         pstatement.setString (1,dept);
         pstatement.setInt(2,minCredit);

         // query database
         ResultSet resultSet = pstatement.executeQuery();
         
         // process query results
         ResultSetMetaData metaData = resultSet.getMetaData();
         int numberOfColumns = metaData.getColumnCount();


         while ( resultSet.next() ) 
         {
            for ( int i = 1; i <= numberOfColumns; i++ )
               System.out.printf( "%-8s\t", resultSet.getObject(i) );
            System.out.println();
         } // end while

         // ensure statement and connection are closed properly                                      
         resultSet.close();                                      
         pstatement.close();                                      
         connection.close();                                     

      } // end try
      catch ( SQLException sqlException ) 
      {
         sqlException.printStackTrace();
      } // end catch
      catch ( ClassNotFoundException classNotFound ) 
      {
         classNotFound.printStackTrace();            
      } // end catch
      catch ( Exception exception ) 
      {
         exception.printStackTrace();            
      } // end catch
   } // end main
} // end class DatabaseTest2
