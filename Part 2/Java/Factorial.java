simport java.util.Scanner;
public class Factorial{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first digit: ");
    int userInput = input.nextInt();
    
    int factorial = 1;
   for(int count = 1; count <= userInput; count++){
       factorial *= count;
          

    }
        System.out.printf("Factorial: %d%n ", factorial);
    }
}

