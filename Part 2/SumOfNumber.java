import java.util.Scanner;
public class SumOfNumber{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    
   int addition = 0;
   for(int count = 1; count <= 100; count++){
       addition += count;
          

    }
        System.out.printf("Sum of 1 - 100: %d%n ", addition);
    }
}
