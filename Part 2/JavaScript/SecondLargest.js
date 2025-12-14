

   let myArray = [1,2,3,4,5,6,7,8,9,10];
   let largest = myArray[0];
   let secondLargest = largest;
   for(let count = 0; count < myArray.length; count++)
         if(myArray[count] > largest)
            largest = myArray[count];
    
   for(let count = 0; count < myArray.length; count++)
         if(myArray[count] < largest)
            secondLargest = myArray[count];
    
        console.log("Largest: ", largest);
        console.log("Second Largest: ", secondLargest);
 
