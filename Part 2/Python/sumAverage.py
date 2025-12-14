
userInputOne = int(input("Enter first digit: "))
userInputTwo = int(input("Enter second digit: ")) 
userInputThree = int(input("Enter third digit: ")) 

addition = userInputOne + userInputTwo + userInputThree
average = addition // 3
product = userInputOne * userInputTwo * userInputThree

largest = userInputOne
smallest = userInputOne

if userInputTwo > largest:
    largest = userInputTwo

if userInputThree > largest:
    largest = userInputThree

if userInputOne > largest:
    largest = userInputOne

if userInputTwo < smallest:
    smallest = userInputTwo


if userInputThree < smallest:
    smallest = userInputThree

if userInputOne < smallest:
    smallest = userInputOne


print("Sum of inputs: ", addition)
print("Average of inputs: ", average )
print("Product of inputs: ", product)
print("largest: ", largest)
print("smallest: ", smallest)

