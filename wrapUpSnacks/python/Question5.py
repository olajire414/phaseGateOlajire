  
def check_armstrong_number(num):
    givenNum = num
    sum_num = 0
    num_length = len(str(num))
                              
    while num != 0: 
       temp = num % 10  
       
       digit = temp ** num_length
       sum_num += digit
       num //= 10             
              
         
    return sum == givenNum;

result = check_armstrong_number(1645)
print(result)

