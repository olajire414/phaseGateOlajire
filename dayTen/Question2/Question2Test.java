import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class Question2Test{

    @Test
    
    public void testThatIHaveAnArrayOfNumbersAndItPrintsIntersection(){
     
     //Given  
    int [] numbers1  ={1,2,2,1};
    
    int [] numbers2  ={2,2};
    
    //When
       
    int [] expectedResult = {2};
       
    int [] actualResult = Question2.getIntersection(numbers1,numbers2);
    
    
    //Check
    assertArrayEquals(expectedResult,actualResult);
    
    }
    
    }
