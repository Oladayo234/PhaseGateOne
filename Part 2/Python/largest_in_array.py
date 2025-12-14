
myArray = [1,2,3,4,5,6,7,8,9,10]
smallest = myArray[0];
for count in range (0,len(myArray)):
 if(myArray[count] > smallest):
    smallest = myArray[count]       
print(smallest)
