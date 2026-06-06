package Pojo;

import java.time.LocalDate;

public class CategoryExpense {
    /*


Category Id : 3
Amount : 200
Description : I spent 200 ruppes for buying notebook and pen.
Date : 2026-06-01
     */
    String category_name;
    LocalDate date;
    int amount;
    String Description;

    public CategoryExpense(String category_name, LocalDate date, int amount, String description) {
        this.category_name = category_name;
        this.date = date;
        this.amount = amount;
        Description = description;
    }

    @Override
    public String toString() {
        return
                "\ncategory_name : " + category_name +
                        "\ndate : " + date +
                        "\nDescription : " + Description +
                        "\namount : " + amount;
    }
}
