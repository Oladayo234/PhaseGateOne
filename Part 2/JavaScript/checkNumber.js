const input = require('prompt-sync')();
userInput = parseInt(input("Enter digit: ")); 

    if(userInput % 10 == 5)
        console.log("Number ends with 5");
    
    else 
        console.log("Number does not end with 5");
  

