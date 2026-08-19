public class Question9{

public static int getNumberOfDivisor(int number){

    if (number == 0)
    {
    return 0;
    } 
     
    int divisor = 1;
    int counter = 0;

    for( int count = 1; count <= number; count ++){
    
    if ( number % divisor == 0){
    
        counter += 1; 
        
        divisor++;
   
}
      
    
}
return counter;   

}


public static void main(String [] args){

System.out.println(getNumberOfDivisor(8));

    
    

    






}

}
