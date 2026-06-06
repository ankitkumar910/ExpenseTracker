package Util;

import Pojo.ExpenseMenu;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;

public class Helper {
    public static String getMonthName(int monthNumber){
        String monthName = Month.of(monthNumber).getDisplayName(TextStyle.FULL, Locale.ENGLISH);
       return monthName;
    }

    public static ExpenseMenu findExpenseMenu(ArrayList<ExpenseMenu> expenseMenu, int expenseId) {

        for(ExpenseMenu e : expenseMenu){
            if(e.id == expenseId) return  e;
        }
        return null;
    }
}
