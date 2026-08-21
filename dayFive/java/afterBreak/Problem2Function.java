public class Problem2Function{



public static void main(String[]args){

    int [] array = {1,2,2,3,3};
    getCountOfOneOccurrenceInArray(array);


}


public static void getCountOfOneOccurrenceInArray(int [] number){

     int singleNumber = 0;
     int index = 0;
     int multipleCounter = 0;
     
     int singleCounter = 0;
 
     for(; index < number.length; index++){
         
            multipleCounter = 0;
         
        for(int secondIndex 0; secondIndex < number.length; secondIndex++){
     
            if(number[index] == number[secondIndex])multipleCounter += 1;
        
        }
      
       if(multipleCounter == 1)
      
          System.out.println(number[index]);
        
      
    }
  //return singleNumber;
 
}


}
