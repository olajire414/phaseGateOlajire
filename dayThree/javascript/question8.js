

let printDivisor = function(number){

    if (number == 0)
    {
    return 0;
    } 
     
    let divisor = 1;
    
    for( let count = 1; count <= number; count ++){
    
    if ( number % divisor == 0){
            
        divisor++;
   
        }

        }
    return divisor;
}

}
