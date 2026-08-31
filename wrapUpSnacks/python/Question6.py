
def get_armstrong_number_from1_to1000(num):
    for number in range(1,num + 1):     
        temp = number
        sum_num = 0     
        num_length = len(str(num))
                             
        while temp != 0:    
            digit = temp % 10
            sum_num += digit ** num_length
            temp //= 10           
            if sum_num == number:
                print(number , end=" ")
                
                
result = get_armstrong_number_from1_to1000(1000)
               
