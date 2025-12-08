import java.util.Arrays;
import java.util.Scanner;
public class CreditCardValidator{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    System.out.println("Hello, kindly enter card details to verify: ");
    String creditCard = input.nextLine();
        
       long[] arrayList = convertToArray(creditCard);
        String CardBrand = typeOfCard(arrayList);
        

        System.out.printf("***Credit Card Type: %s.%n***Credit card Number: %s.%n***Credit Card Digit Length: %d.%n***Credit Card validity Status: %s%n", CardBrand, creditCard, creditCard.length(), checkValidity(arrayList));
    }


    public static long[] convertToArray(String userInput) {

        int length = userInput.length();
        long[] creditCardArray = new long[length];

        for (int index = 0; index < length; index++) {
        creditCardArray[index] = Character.getNumericValue(userInput.charAt(index));
        }

        return creditCardArray;
    }


    public static String typeOfCard(long[] userInput){
        String cardType = " ";
                       
        if(userInput[0] == 4){cardType = "Visa Cards";}
        if(userInput[0] == 5){cardType = "MasterCard";}
        if(userInput[0] == 3 && userInput[1] == 7){
            cardType = "American Express Cards";}
        if(userInput[0] == 6){cardType = "Discover Cards";}

                return cardType;               
     }


 
    public static long singleDigit(long userInput){
        long digit = 0;
        if(userInput < 10){digit += userInput;}
            else{
                long separateDigit = 0;
            for(int count = 0;count < 2; count++){
                long divide = userInput % 10;
                separateDigit += divide;
                userInput /= 10;
                    }
                digit += separateDigit;
            }

        return digit;
    }




    public static long sumOfEvenPosition(long[] userInput){
    long sumOfMultiplyDigit = 0;
    for(int count = userInput.length-2; count >=0 ; count-=2){
        long newNumber = userInput[count]*2;
            sumOfMultiplyDigit += singleDigit(newNumber);
         }
        return sumOfMultiplyDigit;
    }





    public static long sumOfOddPosition(long[] userInput){
    
    long sum = 0;
    for(int count = userInput.length-1; count >= 0; count--){
        if(count % 2 != 0){
            sum += userInput[count];
         }
    }    
    
        return sum;
    }





    public static long sumOfOddandEvenPosition(long[] userInput){

    long OddNumber = sumOfOddPosition(userInput);
    long evenNumber = sumOfEvenPosition(userInput);
    
       long sum = OddNumber + evenNumber; 
        return sum;
    }




    public static String checkValidity(long[] userInput){
        
        if (sumOfOddandEvenPosition(userInput) % 10 == 0){
            return "Valid";
        }   else
            return "Invalid";
    }





}
