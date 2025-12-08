import java.util.Random;
import java.util.Scanner;
public class SimpleArithmeticApp{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    Random rand = new Random();

    int firstRandomNumber= rand.nextInt(50,100);
    int SecondRandomNumber = rand.nextInt(50,100);
    
    int count = 0;
    int userInput = 0;
    int subtraction = 0;
    int sum = 0;
    
 for(count = 0; count < 10; count++){  
        System.out.println("Enter Number: ");
        System.out.println(firstRandomNumber+ "minus"  + SecondRandomNumber);
      System.out.println("Enter Number: ");
    
     if(firstRandomNumber< SecondRandomNumber){
        subtraction = SecondRandomNumber - firstRandomNumber;}
    else
        subtraction = firstRandomNumber- SecondRandomNumber;
    
     if(userInput == subtraction){System.out.println("Correct");
        
     else if(userInput != subtraction){System.out.println("Correct");
              System.out.println("Incorrect");
           System.out.println("Enter Number: ");
            }       
         
        }
           
//        sum += userInput;
//    System.out.println(sum);

    }
}
