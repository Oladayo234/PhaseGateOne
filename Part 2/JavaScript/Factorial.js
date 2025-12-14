const input = require('prompt-sync')();
userInput = parseInt(input("Enter digit: ")); 
    
    let factorial = 1;
   for(let count = 1; count <= userInput; count++){
       factorial *= count;
    }
        console.log("Factorial: %d ", factorial);

