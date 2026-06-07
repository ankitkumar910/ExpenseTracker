package Util;

import Pojo.Customer;

import java.sql.*;

import static Util.DBconfig.*;

public class CustomerUtil {


    public static void addCustomer(Customer customer) {
        String name = customer.name;
        String email = customer.email;



        try {
            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();

            String sql_query = String.
                    format("INSERT INTO Customer(name , email) VALUES ('%s','%s');",
                            name, email);

            int changes = statement.executeUpdate(sql_query);

            if (changes > 0) {
                System.out.println("Customer Added. ✅");
            } else {
                System.out.println("Failed to add Customer.");
            }

            connection.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }


    }

    public static Customer findByEmail(String email) {


        try {
            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();

            String sql_query = String.
                    format("SELECT * FROM Customer WHERE email = '%s';",
                            email);

           ResultSet set = statement.executeQuery(sql_query);
           if(set.next()){
               int user_id = set.getInt("user_id");
               String user_email = set.getString("email");
               String name = set.getString("name");

               return new Customer(user_id,name,user_email);

           }
           connection.close();




        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    public static boolean deleteCustomer(int customerId) {
        String sql_query = String.format("delete from customer where user_id = %d;",customerId);

        try {

            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();


            int changes = statement.executeUpdate(sql_query);
            connection.close();
            if (changes > 0) return true;
            else return false;




        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    ;
}
