import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    public class Question1Test{

    @Test
    
    public void testThatIHaveAnArrayOfNumbersAndOneIsAddedToLastDigitGreaterThan9(){
     
     //Given  
    int [] numbers  ={1,2,2,10};
    
    //When
       
    int [] expectedResult = {1,2,2,1,0};
       
    int [] actualResult = Question1.add1ToLastDigitGreaterThan9(numbers);
    
    
    //Check
    assertArrayEquals(expectedResult,actualResult);
    
    }
    
    
    @Test
    
    public void testThatIHaveAnArrayOfNumbersAndOneIsAddedToLastDigit(){
     
     //Given  
    int [] numbers  ={1,2,2,1};
    
    //When
       
    int [] expectedResult = {1,2,2,2};
       
    int [] actualResult = Question1.add1ToLastDigitLessThan9(numbers);
    
    
    //Check
    assertArrayEquals(expectedResult,actualResult);
    
    }
     
    
    
    
    
    
    
    }
