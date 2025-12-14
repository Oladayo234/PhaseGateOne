public class SmallestInArray{
    public static void main(String[]args){

    int[] myArray = {1,2,3,4,5,6,7,8,9,10};
    int smallest = myArray[0];
   for(int count = 0; count < myArray.length; count++)
         if(myArray[count] < smallest)
            smallest = myArray[count];        
        System.out.println(smallest);

    }
}
