import random
count = 0
userInput = 0
subtraction = 0
addition = 0
number = 0
    
for count in range(1,11):
    first_random_number = random.randint(1,50)
    second_random_number = random.randint(50,100)
    print(first_random_number, "minus"  ,second_random_number)

    userInput = input('Enter number: ')  
    
    if first_random_number < second_random_number:
        subtraction = second_random_number - first_random_number
    elif: first_random_number > second_random_number
        subtraction = first_random_number - second_random_number

    if userInput == subtraction: print("Correct")
        number += 1

    elif: userInput != subtraction print("Correct")
        print("Incorrect")

        userInput = input('Enter number: ') 
            
        addition += userInput  
    
print (addition)
