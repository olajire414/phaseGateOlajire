

  let get_fathers_age = function(int fathers_age,int son_age){
    
    let fathers_age_years_ago = fathers_age - (2 * son_age);
     
    let father_is_twice_old_in = (2 * son_age) - fathers_age;
    
    if ( fathers_age > son_age){ 
    
        fathers_age_years_ago = fathers_age - (2 * son_age);
    
        return fathers_age_years_ago;
        }
        
    
    if ( 2 * son_age > fathers_age){ 
    
        father_is_twice_old_in = (2 * son_age) - fathers_age;
        
       
                        
    }
    return father_is_twice_old_in;
   
    
    }







console.log( get_fathers_age(17,22));
    
    
    
  
