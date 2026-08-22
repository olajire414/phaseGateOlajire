import java.util.Arrays;
public class Level5Question2{

public static void main(String[] args){

int [] list = {-1,-2,-2,-4,-5,6,7,7,8,2,3,4,6};

System.out.println(Arrays.toString(replaceNegativeNumbersWithZero(list)));






}


public static int [] replaceNegativeNumbersWithZero(int [] numbers){

    int [] newArray = new int [numbers.length];
    
    for(int index = 0; index < numbers.length; index++){
    
    if (numbers[index] < 0) newArray[index] = 0;
    
    else {
    
    newArray[index] = numbers[index]; 
    }
      
    
   }



return newArray;



}




}
