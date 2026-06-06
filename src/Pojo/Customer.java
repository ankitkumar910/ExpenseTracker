package Pojo;

public class Customer {
    public String name;
    public String email;
    public int user_id = -1;

    public Customer(int user_id ,String name, String email){
        this.email = email;
        this.name = name;
        this.user_id = user_id;
    }

    public Customer(String name, String email){
        this.email = email;
        this.name = name;
    }
}
