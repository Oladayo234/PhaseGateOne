
    let myArray = [1,2,3,4,5,6,7,8,9,10];
    let reverseArray = [myArray.length];
    let counter = 0
   for(let count = myArray.length-1; count >= 0; count--){
        reverseArray[counter] = myArray[count];
            counter++;
        }       
        console.log(reverseArray);

