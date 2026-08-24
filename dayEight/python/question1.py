

def multiplyEvenByTwoAddOneToOdd(numbers):

    values = []
 
    for number in numbers:
  
        if  number % 2 == 0:
            
            number *= 2
            values.append(number)
        else:
            number += 1
            values.append(number)
            
    return values
            
            
list_1 = [1,2,3,4,5,6,7,8] 

print(multiplyEvenByTwoAddOneToOdd(list_1))          
            
                    
                    
                
                    
