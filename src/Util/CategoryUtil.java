package Util;

import Pojo.Category;

import java.sql.*;
import java.util.ArrayList;

import static Util.DBconfig.*;


public class CategoryUtil {

    public static void addCategory(Category category) {
        String category_name = category.category_name;

        try {
            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();

            String sql_query = String.
                    format("INSERT INTO Category(name) VALUES ('%s');",
                            category_name);

            int changes =  statement.executeUpdate(sql_query);

            if(changes > 0){
                System.out.println("Category Added. ✅");
            }else{
                System.out.println("Failed to add Category.");
            }

            connection.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }


    }

    public static ArrayList<Category> findAllCategory() {

        ArrayList<Category> list = new ArrayList<>();

        try {
            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();

            String sql_query = "select category_id as id , title from category;";

            ResultSet set =  statement.executeQuery(sql_query);

           while (set.next()){
               Category category = new Category(set.getInt("id"),set.getString("title"));
               list.add(category);
           }

            connection.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return list;
    }
}
