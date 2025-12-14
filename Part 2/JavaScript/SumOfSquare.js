const input = require('prompt-sync')();
userInputOne = input("Enter first digit: "); 
userInputTwo = input("Enter second digit: "); 
       
    let squareOfInputOne = userInputOne * userInputOne;
    let squareOfInputTwo = userInputTwo * userInputTwo;

    let sumOfSquares = squareOfInputOne + squareOfInputTwo;
    let subtractionOfSquares = squareOfInputOne - squareOfInputTwo;

console.log("Square of input one: ", squareOfInputOne)
console.log("Square of input two: ", squareOfInputTwo )
console.log("Sum of Squares: ", sumOfSquares)
console.log("difference of Squares: ", subtractionOfSquares)

