import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Question1Test{

    @Test
    
    public void testThatIHaveArrayOfNumbersIfItEvenMultiplyByTwoIfItOddPlusOne(){
       
    int[] number  = {12,17,39};
       
    int [] actual =  Question1Function.multiplyEvenByTwoAddOneToOdd(number);
    
    int [] expected = {24,18,40};
    
   assertArrayEquals(expected[],actual[]);
    
    }
    
    }
