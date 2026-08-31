


 
 let getArmstrongNumberFrom1To1000 = function(num){
   for(let index = 1; index <= num; index++){ 
    
    let temp = index;
    let sum = 0;     
   let numLength = temp.toString().length;
                                 
   while(temp != 0 ){   
   let digit = temp % 10;
   
   sum += Math.pow(digit,numLength); 
   temp = Math.floor(temp/10);           
    }  
    
   if(sum == index){ 
   console.log(index + " "); 
                        }
            
                        }  
}

let result = getArmstrongNumberFrom1To1000(1000);
console.log(result);

