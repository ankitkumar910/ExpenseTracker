package Service;

import Pojo.Customer;
import Pojo.Expense;
import Util.DatabaseConnection;
import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;


public class AppService {
    public static void loadApp() {

        //Greetings and welcome screen
        System.out.println("\n\n");
        System.out.println("Welcome to Expense Tracker !");
        System.out.println("---------------------------------------------------------------------");
        System.out.println("Here you can do many things.\n\n");

        //Load App

        //create database
        DatabaseConnection.createDataBase();
        //Use Expense_Tracker Database
        DatabaseConnection.useExpenseTrackerDB();
        //create Customer Table
        DatabaseConnection.createCustomerTable();
        //create Category Table
        DatabaseConnection.createCategoryTable();
        //create Expense Table
        DatabaseConnection.createExpenseTable();
    }
    public static int runChoice(Scanner sc) {
        System.out.println(""" 
                Choose an operation below.
                1. Add new Customer
                2. Add new Expense
                3. Show your expenses
                4. Summerize your expense
                5. Update Expense
                6. Delete Expense
                7. Delete your account
                """);


        System.out.print("Your choice : ");
        int choice = sc.nextInt();
        sc.nextLine(); //consume the left buffer

        return choice;
    }
    public static String inputEmail(Scanner sc) {

        System.out.print("Enter email : ");

        return sc.nextLine();
    }
    public static void performChoice(Scanner sc,int choice, String email,int user_id) {


        try {

        switch (choice){
            case 1 : AppService.addCustomer(sc, email);
            break;
            case 2 : AppService.addExpense(sc, email);
            break;
            case 3 : ExpenseService.showExpenses(sc,email);
            break;
            case 4 : ExpenseService.summerizeExpensesByEmail(sc,email);
            break;
            case 5 : ExpenseService.updateExpense(sc,email);
            break;
            case 6 : ExpenseService.deleteExpense(sc,email);
            break;
            case 7 : CustomerService.deleteCustomer(sc,email);
            break;
            default:System.out.println("Invalid choice for the operation.");
        }

        } catch (Exception e) {
            System.out.println("Invalid choice.");
            e.printStackTrace();
            return;
        }
    }
    private static void addExpense(Scanner sc, String email) {

        System.out.println("You want to add expense.");
        boolean isUserPresent = CustomerService.userPresent(email);
        if (isUserPresent) {
            System.out.println("Enter the amount : ");
            int amount = sc.nextInt();
            sc.nextLine();
            System.out.println("Choose the category");
            System.out.println("""
                    1. Dairy
                    2. Fashion
                    3. Stationary
                    4. Food
                    """);
            System.out.println("Your Choice :");
            int category_choice = sc.nextInt();
            sc.nextLine();


            if (category_choice == 1 || category_choice == 2 || category_choice == 3 || category_choice == 4) {

                System.out.println("Give a short description about the expense : ");
                String description = sc.nextLine();

                int user_id = CustomerService.getUserId(email);

                Expense expense = new Expense(user_id, category_choice, amount, description);

                if (user_id != -1) {

                    String date_prompt = String.format("Enter date (YYYY-MM-DD) .Default is %tF : ", new Date());
                    System.out.println(date_prompt);
                    String date = sc.nextLine();
                    if (!date.isBlank()) {
                        expense.date = LocalDate.parse(date);
                    }

                    System.out.println("Expense :  ");
                    ExpenseService.addExpense(expense);
                } else {
                    System.out.println("User Not Found. !");
                }

            } else {
                System.out.println("Category Choice is Invalid.");
            }

        } else {
            System.out.println("Email is not registered.");
        }


    }
    private static void addCustomer(Scanner sc, String email) {

        System.out.println("You want to add new customer.");
        System.out.println("Enter name ");
        String name = sc.nextLine();
        System.out.println("Adding the customer....");
        Customer customer = new Customer(name, email);
        CustomerService.addCustomer(customer);
    }

    public static void closeApp() {
        System.out.println("\nThanks for using Expense Tracker.  :) ");
    }
}
