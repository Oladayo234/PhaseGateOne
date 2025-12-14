const input = require('prompt-sync')();
userInputOne = parseInt(input("Enter first digit: ")); 
userInputTwo = parseInt(input("Enter second digit: ")); 
userInputThree = parseInt(input("Enter third digit: ")); 

    let sum = userInputOne + userInputTwo + userInputThree;
    let average = Math.floor(sum / 3);
    let product = userInputOne * userInputTwo * userInputThree;
    let largest = userInputOne;
    let smallest = userInputOne;

    if(userInputTwo > largest){
       largest = userInputTwo;
       }

    if(userInputThree > largest){
       largest = userInputThree;
       }
    if(userInputOne > largest){
       largest = userInputOne;
       }
    if(userInputTwo < smallest){
       smallest = userInputTwo;
       }

    if(userInputThree < smallest){
       smallest = userInputThree;
       }
    if(userInputOne < smallest){
       smallest = userInputOne;
       }

console.log("Sum of inputs: ", sum)
console.log("Average of inputs: ", average )
console.log("Product of inputs: ", product)
console.log("largest: ", largest)
console.log("smallest: ", smallest)

