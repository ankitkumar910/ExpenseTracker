package Pojo;

public class Category {
    public   int category_id = -1;
    public String category_name;
    public Category(int category_id,String category_name){
        this.category_id = category_id;
        this.category_name = category_name;
    }

    @Override
    public String toString() {
        return category_id + ". " + category_name + " ";
    }
}
