public class Question5{
public static void main(String[] args){
boolean result = checkArmstrongNumber(1645);
System.out.println(result);

}   
public static boolean checkArmstrongNumber(int num){
    int givenNum = num;
    int sum = 0; 
    int numLength = String.valueOf(num).length();
                              
   while(num != 0 ){
   int temp = num % 10;
   
   int digit = (int)Math.pow(temp,numLength);
   sum += digit ;
   num /= 10;               
         }  
         
return sum == givenNum;
}

}
