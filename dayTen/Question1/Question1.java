import java.util.Arrays;
public class Question1{

public static void main(String[] args){

int [] num1  = {1,2,3,10};

int [] num2  = {1,2,3,1};

int [] result = add1ToLastDigitGreaterThan9(num1); 
System.out.println(Arrays.toString(result));


int [] result2 = add1ToLastDigitLessThan9(num2); 
System.out.println(Arrays.toString(result2));



}

public static int [] add1ToLastDigitGreaterThan9(int[] numbers){

     int [] newArray = new int[numbers.length + 1];   
    for(int index = numbers.length - 1 ; index < numbers.length; index++){
    
        numbers[numbers.length - 1] += 1;
        if(numbers[numbers.length -1 ] > 9){
        
        int digit = numbers[numbers.length - 1] % 10;
        newArray[index] = digit; 
        
        newArray[index] = 0;       
        numbers[numbers.length - 1] /= 10;
                
       // }           
        
     for(int secIndex = 0; secIndex < numbers.length; secIndex++){
          newArray[secIndex] = numbers[secIndex];       }    
}



}
return newArray;
}



                          
public static int [] add1ToLastDigitLessThan9(int[] numbers){
    
      int [] newArray = new int[numbers.length];
    
    for(int index = numbers.length - 1 ; index < numbers.length; index++){
        numbers[numbers.length - 1] += 1;
        
        if(numbers[numbers.length -1 ] > 9){       
        int digit = numbers[numbers.length - 1] % 10;
        
        newArray[index] = digit; 
        newArray[index] = 0;    
           
        numbers[numbers.length - 1] /= 10;
                
        }           
        
     for(int secIndex = 0; secIndex < numbers.length; secIndex++){
          newArray[secIndex] = numbers[secIndex];    
    }
    
}

return newArray;

    
    }                        
}


