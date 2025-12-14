grocery_list = []
while True:

    menu = """

    1.Add Items.
    2.Remove Item
    3.Show Items
    4.Exit
        """
    print(menu)
    menu = int(input("choose an option: "))

    match menu:
        case 1:     
            count = int(input("How many items are you adding: "))
            for items in range(count):
                add_item = input("add items: ").lower()
                grocery_list.append(add_item) 
            print("added successful")

                

        case 2: 
            count = int(input("How many items are you removing: "))
            for items in range(count):
                remove_item = input("remove items: ").lower()    
                grocery_list.remove(remove_item) 
            print("removed successfuly")

        case 3: 
            count = int(input("How many items are you showing: "))
            for items in range(count):
   
                print(grocery_list) 

        case 4: 
            break


 

            
def add_to_list():
    count = int(input("How many items are you adding: "))
    for items in range(count):
        add_item = input("add items: ").lower()
        grocery_list.append(add_item)
return grocery_list

def remmove_item():
    count = int(input("How many items are you removing: "))
    for items in range(count):
        remove_item = input("remove items: ").lower()    
        grocery_list.remove(remove_item) 
return grocery_list


