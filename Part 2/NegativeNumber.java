import java.util.Scanner;
public class NegativeNumber{
    public static void main(String[]args){
    
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first digit: ");
    int userInput = input.nextInt();
    
    if(userInput > 0){
        System.out.println("it is a positive number");
    }
    else 
        System.out.println("it is not a positive number");

    }
}
