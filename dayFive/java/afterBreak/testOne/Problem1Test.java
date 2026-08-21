import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

    public class Problem1Test{

    @Test
    
    public void testThatIHaveAnIntegerAndItDigitsAddUpToOneDigit(){
       
    int number  = 38;
       
    int actualResult =  ProblemOneFunction.addDigits(number);
    
    int expectedResult = 11;
    
    assertEquals(expectedResult,actualResult);
    
    }
    
    }
