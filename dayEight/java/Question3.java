import java.util.Arrays;

public class Question3{


public static void main(String[] args){

int [] num1 = {13,7,5,9,4,3,1};

int [] num2 = {13,7,5,9,4,3,1};

int [] num3 = {13,7,5,9,4,3,1};

int [] result = sumArrays(num1,num2,num3);

System.out.println(Arrays.toString(result));

}

public static int [] sumArrays(int [] numbers1,int [] numbers2,int [] numbers3){

        int totalSum1 = 0;
        
        int totalSum2 = 0;
        
        int totalSum3 = 0;
        
        
    for(int index = 0; index < numbers1.length; index++){
 
    totalSum1 += numbers1[index];           }
             
                                                                             
       for(int secondIndex = 0; secondIndex < numbers2.length; secondIndex++){
     
        totalSum2 += numbers2[secondIndex];         }
        
            
            for(int thirdIndex = 0; thirdIndex < numbers3.length; thirdIndex++){
         
            totalSum3 += numbers3[thirdIndex];      }
            
            
            
            int [] arrayTotal = new int [3];
            
            arrayTotal[0] = totalSum1;
            
             arrayTotal[1] = totalSum2;
             
              arrayTotal[2] = totalSum3;
              
   return arrayTotal;
                     
       
             
}

}
