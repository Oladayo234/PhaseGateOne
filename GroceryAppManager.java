import java.util.Scanner;
public class GroceryAppManager{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);


   System.out.print("""    
        MENU
    1. Add Item
    2. Remove Item
    3. Show all available items.
    4. exit
    """);
  
    int addToList = input.nextInt();

        switch(addToList){
        case 1 -> {
            System.out.println("How many items are you adding: ");
            int userInput = input.nextInt();

            String[] groceryList = new String [userInput]; 

            while(userInput != -1){
                System.out.print("Enter Item or -1 to stop: ");
                String addItems = input.nextLine();

                for(int count = groceryList.length +1; count >= 0; count--){
                    groceryList[count] = addItems;
            }            
            }
        }
    }

    
    }

}
