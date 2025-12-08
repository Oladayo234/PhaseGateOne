    const input = require('prompt-sync')();
    
    let count = 0
    let userInput = 0
    let subtraction = 0
    let sum = 0
    let number
    
for(count = 0; count < 10; count++){

    let firstRandomNumber = parseInt(Math.random(81,180)*100)
    let secondRandomNumber = parseInt(Math.random(1, 80)*10)
    console.log(firstRandomNumber, "minus"  ,secondRandomNumber)

        userInput = input('Enter number: ')  
    
     if(secondRandomNumber < firstRandomNumber)
        subtraction = secondRandomNumber - firstRandomNumber
    else(firstRandomNumber > secondRandomNumber)
        subtraction = firstRandomNumber - secondRandomNumber
    


     if(userInput == subtraction){console.log("Correct")
            number = count+1
        }
     else if(userInput != subtraction){console.log("Correct")
              console.log("Incorrect")
            userInput = input('Enter number: ') 
            }   
//            sum = sum + number    
           
        }
    console.log("You got: "+ number)
    

