// DatabaseTest1.java
// Example of JDBC

import java.sql.*;


public class DatabaseTest1
{
   // JDBC driver name and database URL - for MySQL
   static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
   static final String DATABASE_URL = "jdbc:mysql://localhost:3306/comp_4410?useLegacyDatetimeCode=false&serverTimezone=America/New_York";

   // launch the application
   public static void main( String args[] )
   {
      Connection connection = null; // manages connection
      Statement statement = null;   // query statement

      // connect to database and query database
      try 
      {
         Class.forName( JDBC_DRIVER ); // load database driver class

         // establish connection to database
         // replace the 2nd parameter with your DB user id
         // replace the 3rd parameter with your DB pwd
         connection = DriverManager.getConnection( DATABASE_URL, "root", "mhossain" );

         // create Statement for querying database
         statement = connection.createStatement();

         // query database
         ResultSet resultSet = statement.executeQuery( "SELECT * FROM student" );

         // process query results
         ResultSetMetaData metaData = resultSet.getMetaData();
         int numberOfColumns = metaData.getColumnCount();
         System.out.println( "All students:\n" );

         for ( int i = 1; i <= numberOfColumns; i++ )
            System.out.printf( "%-8s\t", metaData.getColumnName(i) );
         System.out.println();

         while ( resultSet.next() ) 
         {
            for ( int i = 1; i <= numberOfColumns; i++ )
               System.out.printf( "%-8s\t", resultSet.getObject(i) );
            System.out.println();
         } // end while


         // ensure statement and connection are closed properly                                      
         resultSet.close();
         statement.close();                                      
         connection.close();                                     

      }  // end try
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
}  // end class DatabaseTest1
