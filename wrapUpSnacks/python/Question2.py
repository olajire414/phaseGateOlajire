def getGcdivisorOfTwoNumbers(num1,num2):

    possibleDivisor = 1
    factor = 2
     
    while factor <= num1 and factor <= num2:
        if (num1 % factor == 0 and num2 % factor == 0):
            possibleDivisor = factor
        factor += 1
            
        
    return possibleDivisor 
        
result = getGcdivisorOfTwoNumbers(12,18)  
print(result)      


