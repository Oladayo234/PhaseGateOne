public class SumOfArray{
    public static void main(String[]args){

    int[] myArray = {1,2,3,4,5,6,7,8,9,10};
    int addition = 0;
   for(int count = 0; count < myArray.length; count++)
         addition += myArray[count];
        System.out.println(addition);

    }
}
