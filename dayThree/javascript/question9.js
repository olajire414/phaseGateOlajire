

let getNumberOfDivisor = function( number){

    if (number == 0)
    {
    return 0;
    } 
     
    let divisor = 1;
    let counter = 0;

    for( let count = 1; count <= number; count ++){
    
    if ( number % divisor == 0){
    
        counter += 1; 
        
        divisor++;
   
}
      
    
}
return counter;   

}


console.log(getNumberOfDivisor(8));

    
    

    









