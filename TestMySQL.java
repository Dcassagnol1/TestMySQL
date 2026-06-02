/**
 * Driver program for the JDBC connector and MySQL database used in CS444.
 * @author Jeff Hemmes
 * @version %I%, %G%
 * @since 1.0
 * 
 */
package testmysql;

import java.sql.*;

/**
 * 
 * Main class for the MySQL/JDBC driver program. Includes only a static main
 * method and does not represent an abstract data type. Running the program 
 * successfully is dependent on the setup tasks outlined in the <i>Programming 
 * Assignment 1</i> document.
 * 
 * @author Jeff Hemmes
 */
public class TestMySQL {

    /**
     * Main method. Establishes a connection to the MySQL database through the
     * JDBC connector. Issues a <b>select *</b> SQL query to the database and
     * retrieves the result set. Then iterates over the result set to output
     * each item to the console.
     * 
     * @param args - Command line arguments (not used in this program).
     */
    public static void main(String args[]) {
 
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/animals","cs444","p@sswordCS444")) {
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery("select * from adoptable_pets");
                while(result.next())
                    System.out.println(result.getString(1) + " " + result.getString(2)
                            + " " + result.getString(3) + " " + result.getString(4)
                            + " " + result.getString(5));
            }
        } catch( ClassNotFoundException | SQLException e ) {
            System.err.println(e);
        }
    }
    
    /**
     * Default constructor - Not used. Included only to suppress a particular 
     * Javadoc warning.
     */
    public TestMySQL() {
        
    }
}
