
myArray = [1,2,3,4,5,6,7,8,9,10];
largest = myArray[0];
smallest = myArray[0];
for count in range(len(myArray)):
    if(myArray[count] < smallest):
        smallest = myArray[count]
    if(myArray[count] > largest):
        largest = myArray[count]

print("Smallest: ", smallest)
print("Largest: ", largest)

