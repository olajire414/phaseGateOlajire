public class ProblemTwoFunction{



public static void main(String[]args){

    int [] array = {1,2,2,3,3,5};
    getCountOfOneOccurrenceInArray(array);


}

public static void getCountOfOneOccurrenceInArray(int [] number){

    
     int index = 0;
     int multipleCounter = 0;
     
     
 
     for(; index < number.length; index++){
         
            multipleCounter = 0;
         
        for(int secondIndex = 0; secondIndex < number.length; secondIndex++){
     
            if(number[index] == number[secondIndex])multipleCounter += 1;
        
        }
      
       if(multipleCounter == 1)
      
          System.out.println(number[index]);
        
      
    }
  
 
}


}

