
let countLeapYears = function(number){
    let counter = 0;
for(let year = 1900; year <= number; year++ ){
    
if( year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)  ){
    counter += 1;
            }
   
                    }
    return "Number of leap year: " + counter;  
}

let result = countLeapYears(2025);
console.log(result);


