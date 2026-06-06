package Pojo;

import java.time.LocalDate;
import java.util.Locale;

public class ExpenseMenu {
    public int id;
    public String title;
    public String desc;
    public int amount;
    public LocalDate date;

    public ExpenseMenu(int id, String title, String desc, int amount, LocalDate date) {
        this.id = id;
        this.title = title;
        this.desc = desc;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return id + ". "  + date.toString() + " " + "\t $" + amount  + " " + title.toUpperCase(Locale.ENGLISH) +  "\t"  +  desc;
    }
}
