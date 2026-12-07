
/*
 * Name: Natalia Carbajal
 * Date: December 6, 2026
 * Assignment: Module 9.2
 * Description:This program tests the connection between a Java application
 * and a MySQL database using Java Database Connectivity (JDBC).
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySQLConnectionTest {

    public static void main(String[] args) {

        // Database connection information
        String url = "jdbc:mysql://localhost:3306/databasedb";
        String username = "student1";
        String password = "pass";

        try {
            // Establish a connection to the MySQL database
            Connection connection = DriverManager.getConnection(
                    url, username, password);

            // Display a successful connection message
            System.out.println("Connected to MySQL successfully!");

            // Display the name of the connected database
            System.out.println("Database: " + connection.getCatalog());

            // Create a statement to execute an SQL query
            Statement statement = connection.createStatement();

            // Retrieve the current MySQL user
            ResultSet result = statement.executeQuery(
                    "SELECT CURRENT_USER()");

            // Display the current database user
            if (result.next()) {
                System.out.println(
                        "Current User: " + result.getString(1));
            }

            // Close database resources
            result.close();
            statement.close();
            connection.close();

            // Confirm that the test has completed
            System.out.println("JDBC test completed successfully!");

        } catch (Exception e) {

            // Display an error if the database connection fails
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
