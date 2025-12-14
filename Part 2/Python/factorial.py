userInput = int(input("Enter digit: ")) 
    
factorial = 1
for count in range(1, userInput):
   factorial *= count

print("Factorial: ", factorial)
