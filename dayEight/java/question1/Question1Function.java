import java.util.Arrays;

public class Question1Function{


public static void main(String[] args){

int [] num = {13,7,5,9,4,3,1};

int [] result = multiplyEvenByTwoAddOneToOdd(num);

System.out.println(Arrays.toString(result));

}

public static int [] multiplyEvenByTwoAddOneToOdd(int [] numbers){

 
 for(int index = 0; index < numbers.length; index++){
  
        if(numbers[index] % 2 == 0){
        
            numbers[index] *= 2;   }
            
            else{
            
                numbers[index] += 1;
                    
                    }
                
                                             
 
                                                            }
 
return numbers;

}






}
