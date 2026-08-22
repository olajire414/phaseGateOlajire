import java.util.Arrays;
public class Level5Question1{

public static void main(String[] args){

 int [] num = {1,2,3,4,5,6,7,8,9,1};
 
 System.out.println(Arrays.toString(getSortedPrime(num)));
 
 
}

public static int getSortedPrime(int[] numbers){

        int counter = 0;
        
        int seconIndex = 0;
     
     for(int index = 0; index= numbers.length; index++){
     
            if( numbers[index] ) counter++;
     }
     
     
     
      int [] primeArray = new int[counter];  
      
      for (int index = 0; index < numbers.length; index++){
      
      if(number[index]) primeArray[secondIndex] = numbers[index];
      
      seconIndex++;
      
      
      }
      
      return primeArray;
      
      

}




}
