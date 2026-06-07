package Service;

import Pojo.*;
import Util.CategoryUtil;
import Util.CustomerUtil;
import Util.ExpenseUtil;
import Util.Helper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseService {
    public static void addExpense(Expense expense) {
        ExpenseUtil.addExpense(expense);
    }

    public static void showAllExpensesByEmail(String email) {


        Customer customer = CustomerUtil.findByEmail(email);

        if (customer != null) {
            int user_id = customer.user_id;
            ArrayList<CategoryExpense> expenses = ExpenseUtil.findByUserId(user_id);
            if (!expenses.isEmpty()) System.out.println("Here are all your expenses. ");
            else System.out.println("No expense found!");
            for (CategoryExpense e : expenses) {
                System.out.println(e);
                System.out.println();
            }
        } else {
            System.out.printf("No Customer found with email '%s'%n", email);
        }


    }


    public static void summerizeExpensesByEmail(Scanner sc, String email) {

        System.out.println(""" 
                On which basis you want to summerize?
                1. Category
                2. Monthly
                """);
        System.out.print("Your choice : ");
        int choice = sc.nextInt();
        sc.nextLine(); //consume the buffer

        switch (choice) {
            case 1:
                ExpenseService.summerizeExpensesByCategory(sc, email);
                break;
            case 2:
                ExpenseService.summerizeMonthly(email);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void summerizeMonthly(String email) {
        int customer_id = CustomerService.getUserId(email);
        if (customer_id != -1) {

            ArrayList<ExpenseSummary> summaries = ExpenseUtil.summerizeOnMonth(customer_id);

            if (summaries.size() > 0) {
                System.out.println("Here is summary of expenses monthly.");
                System.out.println("-----------------------------------");
            } else {
                System.out.println("No expense found!");
            }
            for (ExpenseSummary e : summaries) {

                System.out.println(e);
            }


        } else {
            System.out.println("Customer not found. !");
        }
    }

    private static void summerizeExpensesByCategory(Scanner sc, String email) {


        int customer_id = CustomerService.getUserId(email);
        if (customer_id != -1) {

            ArrayList<ExpenseSummary> summaries = ExpenseUtil.summerizeOnCategory(customer_id);

            if (summaries.size() > 0) {
                System.out.println("Here is summary of expenses on the basis of category.");
                System.out.println("----------------------------------------------------");
            } else {
                System.out.println("No expense found!");
            }
            for (ExpenseSummary e : summaries) {

                System.out.println(e);
            }


        } else {
            System.out.println("Customer not found. !");
        }


    }

    public static void showExpenses(Scanner sc, String email) {

        System.out.println("""
                Please select below to show expenses :
                1. Show all expenses
                2. Show between dates
                """);
        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                ExpenseService.showAllExpensesByEmail(email);
                break;
            case 2:
                ExpenseService.showExpensesBetweenDates(email, sc);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void showExpensesBetweenDates(String email, Scanner sc) {


        int customer_id = CustomerService.getUserId(email);
        if (customer_id != -1) {
            System.out.println("Enter the 'From' date(yyyy-mm-dd) : ");
            String dateStr1 = sc.nextLine();

            System.out.println("Enter the 'To' date(yyyy-mm-dd) : ");
            String dateStr2 = sc.nextLine();

            try {
                LocalDate date_from = LocalDate.parse(dateStr1);
                LocalDate date_to = LocalDate.parse(dateStr2);

                ArrayList<Expense> expenses = ExpenseUtil.getExpenses(date_from, date_to, customer_id);

            } catch (Exception e) {
                System.out.println("Error Occurred!\nPlease Enter valid dates");
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Customer not found. !");
        }


    }

    public static void updateExpense(Scanner sc, String email) {



        int customer_id = CustomerService.getUserId(email);
        if (customer_id != -1) {


            ArrayList<ExpenseMenu> expenseMenu = ExpenseUtil.showAllExpenses(customer_id);
            if (expenseMenu.isEmpty()){
                System.out.println("No expenses present.");
                return;
            }
            System.out.println("Please select which one you want to update?");
            System.out.println(" ");
            for(ExpenseMenu menu : expenseMenu){
                System.out.println(menu);
            }
            try {
                System.out.println("Enter your choice (serial number of the expense) : ");
                int expense_id = sc.nextInt();
                sc.nextLine();

                ExpenseMenu menu = Helper.findExpenseMenu(expenseMenu,expense_id);
                System.out.println("The expense is : ");
                System.out.println(menu);
                System.out.println("Leave blank if you don't want to update that specific field.\nPlease choose the updated category : ");
                CategoryService.showAllCategories();
                System.out.println("Your choice : ");
                int category_id = sc.nextInt();
                sc.nextLine();
                if(category_id > 0 && category_id < 5){
                    menu.id = category_id;
                }
                System.out.println("Enter the new amount : ");
                int amount2 = sc.nextInt();
                sc.nextLine();
                if(amount2 > 0){
                    menu.amount = amount2;
                }else{
                    System.out.println("Amount can't be negative. ");
                    return;

                }
                System.out.println("Enter in brief about the expense : ");
                String desc = sc.nextLine();

                if(desc.isBlank()){
                    System.out.println("New description is empty.");
                }
                menu.desc = desc;


                boolean updated = ExpenseUtil.updateExpense(customer_id,menu,expense_id);
                if(updated){
                    System.out.println("Expense updated. ✅");
                }else{
                    System.out.println("Expense not updated.");
                }



            } catch (Exception e) {
                System.out.println("Error Occurred!\nPlease Enter valid choice.");
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Customer not found. !");
        }

    }

    public static void deleteExpense(Scanner sc, String email) {

        int customer_id = CustomerService.getUserId(email);

        if(customer_id == -1) {
            System.out.println("Customer not found");
            return;
        }else{

            ArrayList<ExpenseMenu> expenseMenu = ExpenseUtil.showAllExpenses(customer_id);
            if (expenseMenu.isEmpty()){
                System.out.println("No expenses present.");
                return;
            }
            System.out.println("Please select which one you want to delete?");
            System.out.println(" ");
            for(ExpenseMenu menu : expenseMenu){
                System.out.println(menu);
            }

            try {
                System.out.print("Enter your choice (serial number of the expense) : ");
                int expense_id = sc.nextInt();
                sc.nextLine();

                System.out.printf("Are you sure to delete the expense? (Expense ID : %s)\n",expense_id);
                System.out.print("""
                        1. Yes
                        2. No
                        Your Choice :""");
                int confirm = sc.nextInt();
                sc.nextLine();

                if(confirm == 1){

                    boolean deleted = ExpenseUtil.deleteExpense(customer_id,expense_id);
                    if(deleted){
                        System.out.println("Expense deleted. ✅");
                    }else{
                        System.out.println("Expense not deleted.");
                    }
                }else if (confirm == 2){
                    System.out.println("Okay. Expense will not be deleted.");
                }else{
                    System.out.println("Choose either 1(Yes) or 2(No).");
                    return;
                }

            } catch (Exception e) {
                System.out.println("Error Occurred!\nPlease Enter valid choice.");
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }



    }
}
