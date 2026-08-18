public class Question1{

public static int get_fathers_age(int fathers_age,int son_age){
    
    int fathers_age_years_ago = fathers_age - (2 * son_age);
     
    int father_is_twice_old_in = (2 * son_age) - fathers_age;
    
    if ( fathers_age > son_age){ 
    
        fathers_age_years_ago = fathers_age - (2 * son_age);
    
        return fathers_age_years_ago;
        }
        
    
    if ( 2 * son_age > fathers_age){ 
    
        father_is_twice_old_in = (2 * son_age) - fathers_age;
        
       
                        
    }
    return father_is_twice_old_in;
   
    
    }




public static void main(String [] args){ 


System.out.println( get_fathers_age(17,22));
    
    
    
   } 
    
    }
