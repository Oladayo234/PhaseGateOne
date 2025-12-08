const input = require('prompt-sync')();
let creditCard = input('Hello, kindly enter card details to verify: ');
    console.log("Hello, kindly enter card details to verify: ");
        
       let arrayList = convertToArray(creditCard);
        let CardBrand = typeOfCard(arrayList);      

        console.log(
        `         ***Credit Card Type: ${CardBrand}.
        ***Credit card Number: ${creditCard}.
        ***Credit Card Digit Length: ${creditCard.length}.
        ***Credit Card validity Status: ${checkValidity(arrayList)}`
        );


   function convertToArray(userInput){

        let length = userInput.length;
        let creditCardArray = new Array(length);

        for (let index = 0; index < length; index++) {
        creditCardArray[index] = Number(userInput.charAt(index));
        }

        return creditCardArray;
    }



   function typeOfCard(userInput){
        let cardType = " ";
                       
        if(userInput[0] == 4){cardType = "Visa Cards";}
        if(userInput[0] == 5){cardType = "MasterCard";}
        if(userInput[0] == 3 && userInput[1] == 7){
            cardType = "American Express Cards";}
        if(userInput[0] == 6){cardType = "Discover Cards";}

                return cardType;               
     }


 
   function singleDigit(userInput){

        let digit = 0;
        if(userInput < 10){digit += userInput;}

            else{

                let separateDigit = 0;
            for(let count = 0;count < 2; count++){
                let divide = userInput % 10;
                separateDigit += divide;
                userInput =  Math.floor(userInput/10);
                    }
                digit += separateDigit;
            }

        return digit;
    }




  function sumOfEvenPosition(userInput){
    let sumOfMultiplyDigit = 0;
    for(let count = userInput.length-2; count >=0 ; count-=2){
        let newNumber = userInput[count]*2;
            sumOfMultiplyDigit += singleDigit(newNumber);
         }
        return sumOfMultiplyDigit;
    }





    function sumOfOddPosition(userInput){   
        let sum = 0;
        for(let count = userInput.length-1; count >= 0; count--){
            if(count % 2 != 0){
                sum += userInput[count];
             }
        }    
        
            return sum;
        }





    function sumOfOddandEvenPosition(userInput){
        let OddNumber = sumOfOddPosition(userInput);
        let evenNumber = sumOfEvenPosition(userInput);
        
           let sum = OddNumber + evenNumber; 
            return sum;
        }




    function checkValidity(userInput){
        
        if (sumOfOddandEvenPosition(userInput) % 10 == 0){
            return "Valid";
        }   else
            return "Invalid";
    }
