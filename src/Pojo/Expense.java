package Pojo;

import java.time.LocalDate;

public class Expense {
    public int user_id;
    public int expense_id;
    public int category_id;
    public int amount;
    public String description;
    public LocalDate date = LocalDate.now();

    Expense(int user_id, int category_id, int amount) {

        this.user_id = user_id;
        this.category_id = category_id;
        this.amount = amount;

    }

    public Expense(int user_id, int category_id, int amount, String description) {

        this.user_id = user_id;
        this.category_id = category_id;
        this.amount = amount;
        this.description = description;

    }

    Expense(int user_id, int category_id, int amount, String description, LocalDate date) {

        this.user_id = user_id;
        this.category_id = category_id;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    @Override
    public String toString() {
        return
                        "\nUser Id : " + user_id +
                        "\nExpense Id : " + expense_id +
                        "\nCategory Id : " + category_id +
                        "\nAmount : " + amount +
                        "\nDescription : " + description +
                        "\nDate : " + date;
    }
}
