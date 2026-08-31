


 let checkPerfectNumber = function(number){
        factor = 2;
        sum = 1;
         if(number <= 1){
         
         return false;
         }
                           
         while(factor < number ){
            if(number % factor == 0 )
                sum += factor;
            
            factor++;
         
          console.log("Sum:" + sum);
         }  
         
return sum == number;
}

let result = checkPerfectNumber(12);
console.log(result);
