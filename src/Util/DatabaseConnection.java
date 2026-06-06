package Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static Util.DBconfig.*;

public class DatabaseConnection {


    public static void createDataBase() {

        try {
            Connection db_connection = DriverManager.getConnection(url, user, password);

            // This is less secure. Can't prevent SQL injection , Also all the SQL query is compiled all the time.
            Statement statement = db_connection.createStatement();

            String query = "CREATE DATABASE IF NOT EXISTS " + db_name + " ;";
            boolean created = statement.execute(query);

            if (created) {
                System.out.println("Database Created. ✅");
            }
            // Close the db connection
            db_connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }


    }

    public static void useExpenseTrackerDB() {
        try {
            Connection db_connection = DriverManager.getConnection(url, user, password);

            // This is less secure. Can't prevent SQL injection , Also all the SQL query is compiled all the time.
            Statement statement = db_connection.createStatement();

            String query = "USE " + db_name + ";";
            boolean created = statement.execute(query);

            if (created) {
                System.out.println("Database Connected. ✅");
            }
            // Close the db connection
            db_connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static void createCustomerTable() {
        String db_url = url + db_name;

        try {
            Connection db_connection = DriverManager.getConnection(db_url, user, password);

            // This is less secure. Can't prevent SQL injection , Also all the SQL query is compiled all the time.
            Statement statement = db_connection.createStatement();

            String query = """
                    CREATE TABLE  IF NOT EXISTS Customer(
                    user_id INT PRIMARY KEY AUTO_INCREMENT,
                    name VARCHAR(50) NOT NULL,
                    email VARCHAR(100) UNIQUE);
                    """;
            boolean created = statement.execute(query);

            if (created) {
                System.out.println("Customer Table Created. ✅");
            }
            // Close the db connection
            db_connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static void createCategoryTable() {
        String db_url = url + db_name;

        try {
            Connection db_connection = DriverManager.getConnection(db_url, user, password);

            // This is less secure. Can't prevent SQL injection , Also all the SQL query is compiled all the time.
            Statement statement = db_connection.createStatement();

            String query = """
                    CREATE TABLE  IF NOT EXISTS Category(
                    category_id INT PRIMARY KEY AUTO_INCREMENT,
                    title VARCHAR(100) NOT NULL UNIQUE);
                    """;
            boolean created = statement.execute(query);

            if (created) {
                System.out.println("Category Table Created. ✅");
            }
            // Close the db connection
            db_connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static void createExpenseTable() {
        String db_url = url + db_name;

        try {
            Connection db_connection = DriverManager.getConnection(db_url, user, password);

            // This is less secure. Can't prevent SQL injection , Also all the SQL query is compiled all the time.
            Statement statement = db_connection.createStatement();

            String query = """
                    CREATE TABLE  IF NOT EXISTS Expense(
                    expense_id INT PRIMARY KEY AUTO_INCREMENT,
                    amount INT NOT NULL,
                    date DATE,
                    description VARCHAR(200),
                    user_id INT ,
                    category_id INT,
                    FOREIGN KEY (user_id) REFERENCES Customer(user_id),
                    FOREIGN KEY (category_id) REFERENCES Category(category_id));
                    """;
            boolean created = statement.execute(query);

            if (created) {
                System.out.println("Expense Table Created. ✅");
            }
            // Close the db connection
            db_connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

}
