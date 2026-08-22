
def get_negative_number_replaced_with_zero(numbers):
    my_list = []
           
    for number in numbers:
        if number < 0:
            my_list.append(0)

        else:
            my_list.append(number)
        
    return my_list
    
    
    
    
    
list1 = [--1,-2,-2,4,5,6,7]    
print( get_negative_number_replaced_with_zero(list1))





