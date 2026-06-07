import Service.AppService;
import Service.CustomerService;

import java.util.Scanner;


public class App {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {


        AppRunner();
        // check();
    }

    static void check() {

    }

    static void AppRunner() {

        AppService.loadApp();
        String email = AppService.inputEmail(sc);
        int user_id = CustomerService.getUserId(email);
        if (user_id == -1) {
            System.out.println("User not found.");
            return;
        }
        int choice = AppService.runChoice(sc);

        AppService.performChoice(sc, choice, email, user_id);
        AppService.closeApp();

    }
}