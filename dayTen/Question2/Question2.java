import java.util.Arrays;
public class Question2{

public static void main(String[] args){

    int [] num1 = {1,2,1};
    int [] num2 = {2,1};

    int [] result = getIntersection(num1,num2);
    System.out.println(Arrays.toString(result));

    }

public static int [] getIntersection(int [] numbers1, int [] numbers2){
    int count = 0;
    
    
    for(int index = 0; index < numbers1.length; index++){    
    for(int secIndex = 0; secIndex < numbers2.length; secIndex++){
    
    if(numbers1[index] == numbers2[secIndex]){
        count++;
        break;
                                }                                          
                                    }
                                    
                                    } 
                                    
       int [] newArray = new int [count];
       int newIndex = 0;
       
       for(int index = 0; index < numbers1.length; index++){    
    for(int secIndex = 0; secIndex < numbers2.length; secIndex++){
    
    if(numbers1[index] == numbers2[secIndex]){
        newArray[newIndex] = numbers1[index];
        
        newIndex++;
        break;
        
                 }
             }
         }
       
  return newArray;     
                                   
}

}
