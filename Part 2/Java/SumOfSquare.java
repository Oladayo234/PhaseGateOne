import java.util.Scanner;
public class SumOfSquare{
    public static void main(String[]args){
    
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first digit: ");
    int userInputOne = input.nextInt();
    System.out.print("Enter second digit: ");
    int userInputTwo = input.nextInt();

    int squareOfInputOne = userInputOne * userInputOne;
    int squareOfInputTwo = userInputTwo * userInputTwo;

    int sumOfSquares = squareOfInputOne + squareOfInputTwo;
    int subtractionOfSquares = squareOfInputOne - squareOfInputTwo;

         System.out.printf("Square of input one: %d%nSquare of input two: %d%nSum of Squares: %d%ndifference of Squares: %d%n ", squareOfInputOne, squareOfInputTwo, sumOfSquares, subtractionOfSquares);


    }
}
