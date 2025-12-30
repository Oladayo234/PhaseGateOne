const input = require('prompt-sync')();  
let count = 0;
let userInput = 0;
let subtraction = 0;
let score = 0;
    
    for(count = 0; count < 10; count++){ 
        let firstRandomNumber= Math.floor(Math.random() * 100);
        let SecondRandomNumber = Math.floor(Math.random() * 10);
          console.log (`${firstRandomNumber}+ "-"  + ${SecondRandomNumber}`); 
          userInput = Number(input ("Enter answer: "));

    subtraction = firstRandomNumber- SecondRandomNumber;

    if(userInput == subtraction){
          console.log ("Correct");
        score++;
    }

   else(userInput != subtraction){
          console.log ("Incorrect");
          userInput =Number(input ("Enter answer again: "));
            if(userInput == subtraction)
              console.log ("correct");
    }
    else{
          console.log (`Still incorrect. The answer was ${subtraction}`);     
    }
    }
    console.log("\n--- Game Over ---");      
    console.log ("\nTotal correct answers: " + score);


    

