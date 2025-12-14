const input = require('prompt-sync')();
userInput = parseInt(input("Enter digit: ")); 

if (userInput > 0)
    console.log("it is a positive number")

else
    console.log("it is not a positive number")
