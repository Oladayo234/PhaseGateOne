import java.util.Arrays;
public class MinimumAndMaximum{
    public static void main(String[]args){

    int[] myArray = {1,2,3,4,5,6,7,8,9,10};
    int largest = myArray[0];
    int smallest = myArray[0];
   for(int count = 0; count < myArray.length; count++){
         if(myArray[count] < smallest)
            smallest = myArray[count];
         if(myArray[count] > largest)
            largest = myArray[count];
          

    }
        System.out.printf("Smallest: %d%nLargest: %d%n", smallest, largest);
    }
}
