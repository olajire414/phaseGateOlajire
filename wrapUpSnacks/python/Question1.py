
def get_factorial(number):
    
    if(number <= 0):
        return 1

    else:    
        factorial = 1
        for number in range(1,number + 1):
            factorial *= number;
                  
        return factorial
    
result = get_factorial(5)
print(result);

