public class Question8{

public static int printDivisor(int number){

    if (number == 0)
    {
    return 0;
    } 
     
    int divisor = 1;
    
    for( int count = 1; count <= number; count ++){
    
    if ( number % divisor == 0){
            
        divisor++;
   
        }

        }
    return divisor;
}

}
