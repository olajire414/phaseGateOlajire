

let checkStrongNumber = function(number){
    
    if(number <= 0){
    return false;
    }
    
    let givenNum = number;
    let sum = 0;
    
    while(number > 0){
    let digit = number % 10;
    let factorial = 1;
    
    for(let index = 1; index <= digit; index++){
    factorial *= index;
    
    }
    sum += factorial;
    number /= 10;
    }
    
    return sum == givenNum;
}

let result = checkStrongNumber(1);
 console.log(result);


