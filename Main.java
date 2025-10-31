import java.util.Scanner;

import enums.*;

public class Main {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in); // Create a Scanner object
        MenuOption choice;
        int counter = 1;


        do{
            MenuOption.showMenu();
            choice = MenuOption.fromOrdinal(Integer.parseInt(scan.nextLine()));//changes the user imput into an int
            
            //switch for printing enum menu
            switch (choice) {
                case ANUAL:
                        System.err.print("What month is it? ");
                        int month = Integer.parseInt(scan.nextLine());
                        if (month < 0 || month > 12) {//chek that the number is in range
                            System.err.println("Choose between 1 - 12");
                            break;
                        }//end if
                        double amount = month*(Month.getMonthlyIncome() - Month.getMonthlyExpenses());
                        System.err.println("Max amount saved: " + amount);
                        break;
                    case MONTHLY:
                        System.err.println("Month | Amount");
                        for (Month mon : Month.values()) {
                            System.err.println(mon.name() + "|" + mon.monthlyIdealBudget());
                        }//end for each
                        break;
                    case EXIT:
                        System.err.println("Have a nice day");
                        break;
            }
        }while(choice != MenuOption.EXIT);
        scan.close();
    }//static void main
}//class Main