

def get_perfect_number_from1_to1000(num):
                
   for number in range(1, num + 1):
         factor = 1
         sum_num = 0
                                           
         while factor < number:
            if number % factor == 0:
                sum_num += factor        
             
            factor += 1                                                             
         if sum_num == number and number > 1:
             print(number, end=" ")
        
             
result = get_perfect_number_from1_to1000(1000)

