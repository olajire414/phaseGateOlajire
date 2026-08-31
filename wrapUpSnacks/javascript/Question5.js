 
let checkArmstrongNumber = function(num){
    let givenNum = num;
    let sum = 0; 
    let numLength = num.toString().length;
                              
   while(num != 0 ){
   let temp = num % 10;
   
   let digit = Math.pow(temp,numLength);
   sum += digit ;
   num = Math.floor(num/10);               
         }  
         
return sum == givenNum;
}

let result = checkArmstrongNumber(1645);
console.log(result);

