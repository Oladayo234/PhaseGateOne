
myArray = [1,2,3,4,5,6,7,8,9,10]
reverseArray = []
counter = 0

for count in range (len(myArray)-1, 0, -1):
    reverseArray[counter] = myArray[count]
    counter+=1
       
print(reverseArray)
