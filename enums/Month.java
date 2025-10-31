package enums;

public enum Month {
    JANUARY(1),
    FEBRUARY(2),
    MARCH(3),
    APRIL(4),
    MAY(5),
    JUNE(6),
    JULY(7),
    AUGUST(8),
    SEPTEMBER(9),
    OCTOBER(10),
    NOVEMBER(11),
    DECEMBER(12);

    
    private static final double MONTHLY_INCOME = 50000.00;
    private static final double MONTHLY_EXPENSES = 23400.00;

    private final int index;
    
    Month(int index){
        this.index = index;
    }//end Month (constructor)

    public static double getMonthlyIncome(){
        return MONTHLY_INCOME;
    }

    public static double getMonthlyExpenses(){
        return MONTHLY_EXPENSES;
    }

    public double monthlyIdealBudget(){//shows how much money could be saved every month
        return index*(MONTHLY_INCOME-MONTHLY_EXPENSES);
    }//end monthlyIdealBudget
}//end enum Month