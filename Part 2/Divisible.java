import java.util.Scanner;
public class Divisible{
    public static void main(String[]args){
    
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first digit: ");
    int userInput = input.nextInt();
    
//    int division = userInput % 3;

    if(userInput % 3 == 0){
        System.out.println("it is divisible");
    }
    else 
        System.out.println("it is not divisible");

    }
}
