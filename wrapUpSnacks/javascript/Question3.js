


let getLcm = function(num1,num2){
     
    let lcm;
    if(num1 > num2)
    lcm = num1;
    else{
    lcm = num2;
    }
    
    while(true){
    if(lcm % num1 == 0 && lcm % num2 == 0)
    return lcm;
    lcm++;
    
    }                        

}

let result = getLcm(12,18) ;
console.log(result);
