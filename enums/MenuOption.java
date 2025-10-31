package enums;

public enum MenuOption {
        ANUAL("Anual budget"),
        MONTHLY("Monthly budget"), 
        EXIT("Exit program");

        //we decalre var
        private final String description;

        //we give MenuOption it's format
        MenuOption(String description){
            this.description = description;
        }//end MenuOption (constructor)

        //Only get, since its a constant and can't be changed
        public String getDescription(){
            return description;
        }

        public static void showMenu(){//it will print the menu
            System.err.println("------- Budget Calculator -------");//name of the program
            for (MenuOption option : MenuOption.values()) {//for each to show the menu
                System.err.println(option.ordinal()+1 +")" + option.getDescription());//prints the number of the option and shows the description 
            }//end foreach
            System.err.print("Choose (1 - " + MenuOption.values().length + "): ");//we print the so the user knows what to do
        }//end showMenu

        //we change the user input into a constant of enum
        public static MenuOption fromOrdinal(int choice){ 
            if (choice < 1 || choice>values().length) {//if the user inputs a number ouside of the range of the enum
                throw new IllegalArgumentException();//shows a specific error
            }//end if
            return values()[choice-1];//-1 so the index is correct
        }//
}//ends enum MenuOption
