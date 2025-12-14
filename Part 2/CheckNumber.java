import java.util.Scanner;
public class CheckNumber{
    public static void main(String[]args){
    
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first digit: ");
    int userInput = input.nextInt();
    
    if(userInput % 10 == 5){
        System.out.println("Number ends with 5");
    }
    else 
        System.out.println("Number does not end with 5");

    }
}
