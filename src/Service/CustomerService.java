package Service;

import Pojo.Customer;
import Util.CustomerUtil;
import Util.DatabaseConnection;

import java.sql.ResultSet;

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
}
