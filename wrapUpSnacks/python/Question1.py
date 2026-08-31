
def getFactorial(number):
    
    if(number <= 0):
        return 1

    else:    
        factorial = 1
        for number in range(1,number + 1):
            factorial *= number;
                  
        return factorial
    
result = getFactorial(5)
print(result);

