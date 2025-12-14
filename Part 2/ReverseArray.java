import java.util.Arrays;
public class ReverseArray{
    public static void main(String[]args){

    int[] myArray = {1,2,3,4,5,6,7,8,9,10};
    int[] reverseArray = new int [myArray.length];
    int counter = 0;
   for(int count = myArray.length-1; count >= 0; count--){
        reverseArray[counter] = myArray[count];
            counter++;
        }       
        System.out.println(Arrays.toString(reverseArray));
    }
}
