import java.util.Scanner;
public class sumAverage{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);

    System.out.print("Enter first digit: ");
    int userInputOne = input.nextInt();

    System.out.print("Enter second digit: ");
    int userInputTwo = input.nextInt();

    System.out.print("Enter third digit: ");
    int userInputThree = input.nextInt();

    int sum = userInputOne + userInputTwo + userInputThree;
    int average = sum / 3;

    int product = userInputOne * userInputTwo * userInputThree;
    
    int largest = userInputOne;
    int smallest = userInputOne;


    if(userInputTwo > largest){
       largest = userInputTwo;
       }

    if(userInputThree > largest){
       largest = userInputThree;
       }
    if(userInputOne > largest){
       largest = userInputOne;
       }
    if(userInputTwo < smallest){
       smallest = userInputTwo;
       }

    if(userInputThree < smallest){
       smallest = userInputThree;
       }
    if(userInputOne < smallest){
       smallest = userInputOne;
       }
         System.out.printf("Sum of inputs: %d%nAverage of inputs: %d%nProduct of inputs: %d%nlargest: %d%nSmallest: %d%n ", sum, average, product, largest, smallest);


    }
}
