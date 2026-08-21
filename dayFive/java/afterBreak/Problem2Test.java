import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

    public class Problem2Test{

    @Test
    
    public void testThatIHaveAnArrayItPrintsLargestOccurrence(){
       
    int [] number  = {2,2,1};
       
    int actualResult =  ProblemOneFunction.addDigits(number);
    
    int expectedResult = 1;
    
    assertEquals(expectedResult,actualResult);
    
    
    }
    
    }
