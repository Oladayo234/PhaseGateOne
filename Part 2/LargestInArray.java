public class LargestInArray{
    public static void main(String[]args){

    int[] myArray = {1,2,3,4,5,6,7,8,9,10};
    int largest = myArray[0];
   for(int count = 0; count < myArray.length; count++)
         if(myArray[count] > largest)
            largest = myArray[count];        
        System.out.println(largest);

    }
}
