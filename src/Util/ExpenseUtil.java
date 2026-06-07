package Util;

import Pojo.CategoryExpense;
import Pojo.Expense;
import Pojo.ExpenseMenu;
import Pojo.ExpenseSummary;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

import static Util.DBconfig.*;

public class ExpenseUtil {

    public static void addExpense(Expense expense) {


        try {
            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();

            String sql_query = String.
                    format("INSERT INTO Expense(amount,date,description,user_id,category_id) VALUES (%d,'%tF','%s',%d,%d);",
                            expense.amount, expense.date, expense.description, expense.user_id, expense.category_id);

            int changes = statement.executeUpdate(sql_query);

            if (changes > 0) {
                System.out.println("Expense Added. ✅");
            } else {
                System.out.println("Failed to add expense.");
            }


            connection.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }


    }


    public static ArrayList<CategoryExpense> findByUserId(int userId) {

        ArrayList<CategoryExpense> expensesList = new ArrayList<>();

        try {

            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();

            String sql_query = String.
                    format("select title,amount,description,date from expense join category on category.category_id = expense.category_id where user_id = %d",
                            userId);

            ResultSet set = statement.executeQuery(sql_query);
            while (set.next()) {

                String expense_title = set.getString("title");
                int amount = set.getInt("amount");
                LocalDate date = set.getDate("date").toLocalDate();
                String description = set.getString("description");


                CategoryExpense expense = new CategoryExpense(expense_title, date, amount, description);
                expensesList.add(expense);


            }
            connection.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return expensesList;
    }

    public static ArrayList<ExpenseSummary> summerizeOnCategory(int customer_id) {

        String sql_query = String.format("select title as name , sum(amount) as amount from expense join category on category.category_id = expense.category_id where user_id = %d group by category.category_id;", customer_id);
        ArrayList<ExpenseSummary> list = new ArrayList<>();
        try {

            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();


            ResultSet set = statement.executeQuery(sql_query);
            while (set.next()) {

                String expense_title = set.getString("name");
                int amount = set.getInt("amount");
                ExpenseSummary expenseSummary = new ExpenseSummary(expense_title, amount);
                list.add(expenseSummary);

            }
            connection.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public static ArrayList<ExpenseSummary> summerizeOnMonth(int customerId) {

        String sql_query = String.format("select Month(date) as name , sum(amount) as amount from expense join category on category.category_id = expense.category_id where user_id = %d group by Month(date);", customerId);
        ArrayList<ExpenseSummary> list = new ArrayList<>();
        try {

            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();


            ResultSet set = statement.executeQuery(sql_query);
            while (set.next()) {

                String expense_title = set.getString("name");
                int amount = set.getInt("amount");

                int monthNumber = Integer.parseInt(expense_title);
                ExpenseSummary expenseSummary = new ExpenseSummary(Helper.getMonthName(monthNumber), amount);
                list.add(expenseSummary);

            }
            connection.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public static ArrayList<Expense> getExpenses(LocalDate dateFrom, LocalDate dateTo, int customer_id) {
        ArrayList<Expense> list = new ArrayList<>();
        String sql_query = String.format("select * from expense where user_id=%d  and  (date between '%tF' and '%tF') order by date;", customer_id, dateFrom, dateTo);


        try {

            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();


            ResultSet set = statement.executeQuery(sql_query);
            while (set.next()) {

                int user_id;
                int expense_id;
                int category_id;
                int amount;
                String description;
                LocalDate date;


            }
            connection.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public static ArrayList<ExpenseMenu> showAllExpenses(int customerId) {
        String sql_query = String.format("select expense_id as id,amount,date,description,title from expense join category on expense.category_id = category.category_id where user_id = %d;", customerId);
        ArrayList<ExpenseMenu> list = new ArrayList<>();

        try {

            Connection connection = DriverManager.getConnection(db_url, user, password);
            Statement statement = connection.createStatement();


            ResultSet set = statement.executeQuery(sql_query);
            while (set.next()) {
                LocalDate localDate = set.getDate("date").toLocalDate();
                ExpenseMenu menu = new ExpenseMenu(set.getInt("id"), set.getString("title"), set.getString("description"), set.getInt("amount"), localDate);
                list.add(menu);

            }
            connection.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    public static boolean updateExpense(int customerId, ExpenseMenu menu,int expense_id) {

        String sql_query = String.format("update expense set amount = %d, description = '%s' , category_id = %d where expense_id = %d and user_id = %d;",menu.amount,menu.desc,menu.id,expense_id,customerId);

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

    public static boolean deleteExpense(int customerId,int expense_id) {

        String sql_query = String.format("delete from expense where expense_id = %d and user_id = %d;",expense_id,customerId);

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
}
