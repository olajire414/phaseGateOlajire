
 let getGcdivisorOfTwoNumbers = function( num1,num2){
    let possibleDivisor = 1; 
    let  factor = 2;
     
        while (factor <= num1 && factor <= num2) {
         if (num1 % factor == 0 && num2 % factor == 0)
            possibleDivisor = factor;
                factor++;
        }
return possibleDivisor ;
}

let result = getGcdivisorOfTwoNumbers(12,18);
console.log(result);

