import java.util.Scanner;
public class GroceryAppManager{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);

    System.out.println("How many items are you adding: ");
    int numberOfItem = input.nextInt();

    String[] GroceryList = new String [numberOfItem];
    boolean isTrue = True;

    String option = """    
        MENU
    1. Add Item
    2. Remove Item
    3. Show all available items.
    """;
  
    int addItem = input.nextInt();

        switch(addItem){
        case 1 -> {
            System.out.println("How many items are you adding: ");
            int numberOfItem = input.nextInt();

            String[] GroceryList = new String [numberOfItem]; 

            while(userInput != -1){
                System.out.print("Enter Item: ");
                int userInput = input.nextInt();

            for(int count = GroceryList.length +1; count = 0; count++){
                    userInput = groceryList[count];
            }            
            }
        }

    }

    
    }

}
