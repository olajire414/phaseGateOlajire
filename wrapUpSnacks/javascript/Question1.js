


let getFactorial = function(number){
   
    if(number <= 0){
    return 0;
    }      
    let factorial = 1;
    for( let index = number;index >= 1; index--)
        factorial *= index;
                  
    return factorial;
    
    }





let result = getFactorial(5);
console.log(result);


