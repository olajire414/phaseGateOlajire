def get_gcdivisor_of_two_numbers(num1,num2):

    possible_divisor = 1
    factor = 2
     
    while factor <= num1 and factor <= num2:
        if (num1 % factor == 0 and num2 % factor == 0):
            possible_divisor = factor
        factor += 1
            
        
    return possible_divisor 
        
result = get_gcdivisor_of_two_numbers(12,18)  
print(result)      


