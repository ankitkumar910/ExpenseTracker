package Pojo;

public class ExpenseSummary {
    String category_name;
    int total;

    public ExpenseSummary(String category_name, int total) {
        this.category_name = category_name;
        this.total = total;
    }

    @Override
    public String toString() {

        return category_name + " : " + total;
    }
}
