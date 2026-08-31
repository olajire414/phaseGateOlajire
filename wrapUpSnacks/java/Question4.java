public class Question4{
public static void main(String[] args){
boolean result = checkPerfectNumber(12);
System.out.println(result);

}
public static boolean checkPerfectNumber(int number){
        int factor = 2;
        int sum = 1;
         if(number <= 1){
         
         return false;
         }
                           
         while(factor < number ){
            if(number % factor == 0 )
                sum += factor;
            
            factor++;
         
          System.out.println("Sum:" + sum);
         }  
         
return sum == number;
}

}
