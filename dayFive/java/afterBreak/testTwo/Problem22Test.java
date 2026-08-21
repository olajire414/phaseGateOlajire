import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

    public class Problem22Test{

    @Test
    
    public void testThatIHaveAnArrayItPrintsLargestOccurrence(){
    
    //Given
    
     int [] numbers  = {2,2,1};
        
     
     //When
     int number = 1;
           
    int actualResult =  ProblemTwoFunction.getCountOfOneOccurrenceInArray(number);
    
    int expectedResult = 0;
    
    //Check
    
    assertEquals(expectedResult,actualResult);
    
    
    }
    
    }
       
