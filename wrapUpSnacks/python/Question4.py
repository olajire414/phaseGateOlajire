
def check_perfect_number(number):
    factor = 2
    sum_num = 1
    if number <= 1:
        return false

    while factor < number: 
       if number % factor == 0: 
        sum_num += factor
       factor += 1
       
          
         
    return sum_num == number
    
result = check_perfect_number(12)
print(result)

