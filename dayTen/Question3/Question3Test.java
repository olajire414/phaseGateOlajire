import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class Question3Test{

    @Test
    
    public void testThatIHaveAnArrayOfNumbers_CheckIfElementssAreDistinctOrNot(){
     
     //Given  
    int [] numbers  ={1,2,3,10};
    
    //When
       
    boolean expectedResult = true;
       
    boolean actualResult = Question3.checkDistinctDigits(numbers);
    
    
    //Check
    assertEquals(expectedResult,actualResult);
    
    }
    
    }
