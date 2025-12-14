const input = require('prompt-sync')();
userInput = parseInt(input("Enter digit: ")); 

    if(userInput % 3 == 0)
        console.log("it is divisible");
    
    else 
        console.log("it is not divisible");

