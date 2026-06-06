package Service;

import Pojo.Category;
import Util.CategoryUtil;

import java.util.ArrayList;

public class CategoryService {
    public static void showAllCategories() {
        ArrayList<Category> list = CategoryUtil.findAllCategory();

        if(!list.isEmpty()){
            for(Category category : list) System.out.println(category);
        }else{
            System.out.println("No category available.");
        }

    }
}
