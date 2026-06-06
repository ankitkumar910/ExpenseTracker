import Pojo.Customer;
import Pojo.Expense;
import Service.AppService;
import Service.CustomerService;
import Service.ExpenseService;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.*;


public class App {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {


        AppRunner();
       // check();
    }

    static void check() {

    }

    static  void AppRunner(){

            AppService.loadApp();
            int choice = AppService.runChoice(sc);
            String email = AppService.inputEmail(sc);
            AppService.performChoice(sc, choice, email);
            AppService.closeApp();

    }
}