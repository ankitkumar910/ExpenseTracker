package Service;

import Pojo.Customer;
import Util.CustomerUtil;
import Util.DatabaseConnection;

import java.sql.ResultSet;
import java.util.Scanner;

public class CustomerService {
    public static void addCustomer(Customer customer){
        CustomerUtil.addCustomer(customer);
    }

    public static boolean userPresent(String email) {
        Customer customer = CustomerUtil.findByEmail(email);

        return customer != null;
    };

    public static int getUserId(String email) {

        Customer customer = CustomerUtil.findByEmail(email);
       if(customer != null)  return  customer.user_id;

       return -1;

    }

    public static void deleteCustomer(Scanner sc, String email) {
        int customer_id = getUserId(email);

        if(customer_id == -1) {
            System.out.println("User Not Found.");
            return;
        }
        System.out.printf("Do you want to delete your account('%s') ?\n1.Yes\n2.No\nYour choice(1/2) : ",email);
        int confirm = sc.nextInt();
        sc.nextLine();
        if(confirm == 1){
            boolean userDeleted = CustomerUtil.deleteCustomer(customer_id);
            if (userDeleted){
                System.out.println("Account deleted. ✅");
            }else{
                System.out.println("Something went wrong while deleting your account.");
            }
        }else if(confirm == 2){
            System.out.println("Account will not be deleted.");
        }else{
            System.out.println("You entered a wrong choice. ");
        }
    }
}
