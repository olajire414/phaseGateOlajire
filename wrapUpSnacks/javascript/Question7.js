
 let getPerfectNumberFrom1To1000 = function(num){
        
        
   for(let index = 1; index <= num; index++){ 
         let factor = 1;
         let sum = 0;                                  
         while( factor < index){
         
         if(index % factor == 0){
         sum += factor;         
         }     
         factor++;         
                                            }         
         if(sum == index && index > 1){ 
             console.log(index + " ");     
         }
                                            
         }
       
}

let result = getPerfectNumberFrom1To1000(1000);
console.log(result);

  
