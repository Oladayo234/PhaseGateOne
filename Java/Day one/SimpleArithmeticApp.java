import java.util.Random;
import java.util.Scanner;
public class SimpleArithmeticApp{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    Random rand = new Random();
    
    int count = 0;
    int userInput = 0;
    int subtraction = 0;
    int score = 0;

    for(count = 0; count < 10; count++){ 
        int firstRandomNumber= rand.nextInt(20,40);
        int SecondRandomNumber = rand.nextInt(1,19);
        System.out.println(firstRandomNumber + "-"  + SecondRandomNumber); 
        System.out.println("Enter answer: ");
        userInput = input.nextInt();

        subtraction = firstRandomNumber- SecondRandomNumber;

        if(userInput == subtraction){
            System.out.println("Correct");
            score++;
        }

       else if(userInput != subtraction){
            System.out.println("Incorrect");
            System.out.println("Enter answer again: ");
            userInput = input.nextInt();
                if(userInput == subtraction)
                System.out.println("correct");
        }
        else
            System.out.println("Incorrect");     

        }
        System.out.println("\nYou got  " + score + "correct");

    }
}
