public class DynamicSkip{
public static void main(String[] args){



    for(int number = 1; number <= 100; number++){
    
    if(number % 3 == 0 && number % 5 == 0 && number % 7 == 0){
    
    System.out.println("hello/world/orion");
    }
    
    else{
         number %= 10;
         
         System.out.println(number + " ");
         
         number /= 10;
           
    }
    
     
}

}

}
