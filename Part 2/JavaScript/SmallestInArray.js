
    let myArray = [1,2,3,4,5,6,7,8,9,10]
    let smallest = myArray[0];
   for(let count = 0; count < myArray.length; count++)
         if(myArray[count] < smallest)
            smallest = myArray[count];        
        console.log(smallest)
