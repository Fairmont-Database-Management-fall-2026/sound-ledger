// This program displays the results of a query on a database
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class DatabaseGui extends JFrame
{
   private JLabel idLabel;
   private JLabel pwdLabel;
   private JTextField idField;
   private JPasswordField pwdField;
   private JTextField queryField;

   private JButton loginButton;
   private JButton queryButton;

   private JPanel loginPanel;
   private JPanel queryPanel;

   private JTable table;
   private JScrollPane scroller;

   private Connection connection;

   public DatabaseGui()
   {
      setLayout(new FlowLayout());

      // create GUI componenets for login
      loginPanel = new JPanel();
      idLabel = new JLabel("User Id");
      pwdLabel = new JLabel("Password");
      idField = new JTextField(10);
      pwdField = new JPasswordField(10);

      loginButton = new JButton("Login");
      loginPanel.setLayout(new GridLayout(2,2,0,5));
      loginPanel.add(idLabel);
      loginPanel.add(idField);
      loginPanel.add(pwdLabel);
      loginPanel.add(pwdField);
      add(loginPanel);
      add(loginButton);

      LoginHandler lhandler = new LoginHandler();
      loginButton.addActionListener(lhandler);

      // create GUI componenets for query
      queryPanel = new JPanel();
      queryField = new JTextField(30);
      queryButton = new JButton("Submit");
      queryButton.setEnabled(false);
      queryPanel.setLayout(new BoxLayout(queryPanel,BoxLayout.X_AXIS));
      queryPanel.setBorder(BorderFactory.createTitledBorder("Query"));
      queryPanel.add(queryField);
      queryPanel.add(queryButton);
      add(queryPanel);

      QueryHandler qhandler = new QueryHandler();
      queryButton.addActionListener(qhandler);

      WindowHandler window = new WindowHandler();
      this.addWindowListener(window);
   }

   // inner class for handling login
   private class LoginHandler implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         String id = idField.getText();
         char[] p = pwdField.getPassword();
         String pwd = new String(p);

         // JDBC driver name and database URL - for MySQL
         String driver = "com.mysql.cj.jdbc.Driver";
         String url = "jdbc:mysql://localhost:3306/comp_4410?useLegacyDatetimeCode=false&serverTimezone=America/New_York";

         try {
         // Load the JDBC driver to allow connection to the database
            Class.forName( driver );

            // establish connection to database
            connection = DriverManager.getConnection(url, id, pwd);

            loginButton.setEnabled(false);
            queryButton.setEnabled(true);

         }
         catch(ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Failed to load JDBC driver!");
            System.exit(1);
         }
         catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Access denied!");
            return;
         }
      }
   }

   // inner class for handling query
   private class QueryHandler implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         String query = queryField.getText();
         Statement statement;
         ResultSet resultSet;
         try {
            statement = connection.createStatement();
            resultSet = statement.executeQuery(query);

            //If there are no records, display a message
            if(!resultSet.next()) {
               JOptionPane.showMessageDialog(null,"No records found!");
               return;
            }
            else {
               // columnNames holds the column names of the query result      
               Vector<Object> columnNames = new Vector<Object>(); 

               // rows is a vector of vectors, each vector is a vector of
               // values representing a certain row of the query result
               Vector<Object> rows = new Vector<Object>();
 
               // get column headers
               ResultSetMetaData metaData = resultSet.getMetaData();

               for(int i = 1; i <= metaData.getColumnCount(); ++i)
                  columnNames.addElement(metaData.getColumnName(i));

               // get row data
               do {
                  Vector<Object> currentRow = new Vector<Object>();
                  for(int i = 1; i <= metaData.getColumnCount(); ++i)
                     currentRow.addElement(resultSet.getObject(i));
                  rows.addElement(currentRow);
               } while(resultSet.next()); //moves cursor to next record

               if(scroller!=null)
                  getContentPane().remove(scroller);

               // display table with ResultSet contents
               table = new JTable(rows, columnNames);
               table.setPreferredScrollableViewportSize(new Dimension(400, 10*table.getRowHeight()));
               //table.doLayout();

               scroller = new JScrollPane(table);
               getContentPane().add(scroller);
               validate();
            }

            statement.close();
         }

         catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Query error!", JOptionPane.ERROR_MESSAGE);
         }
      }
   }

   // inner class for handling window event
   private class WindowHandler extends WindowAdapter
   {
      public void windowClosing(WindowEvent e)
      {
         try {
            if(connection!=null)
               connection.close();
         }
         catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Unable to disconnect!");
         }
         System.exit(0);
      }
   }

   public static void main(String args[])
   {
      DatabaseGui db = new DatabaseGui();
      db.setSize(500,500);
      db.setResizable(false);
      db.setTitle("Accessing a Database using a GUI");
      db.setVisible(true);

   }

}
