
def get_fathers_age(fathers_age,son_age):

    fathers_age_years_ago = fathers_age - (2 * son_age)
     
    father_is_twice_old_in = (2 * son_age) - fathers_age

    if fathers_age > son_age:
    
        fathers_age_years_ago = fathers_age - (2 * son_age)
    
        return fathers_age_years_ago
    
    if 2 * son_age > fathers_age:
    
        father_is_twice_old_in = (2 * son_age) - fathers_age
            
        return 0
            


print( get_fathers_age(50,22) ) 
    
    
    
    
 

