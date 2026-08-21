public class ProblemOneFunction{

public static int addDigits(int number){

 int sumDigits = 0;
 
 while(number != 0){
  
  int digit = number % 10;
  
  sumDigits += digit;
  
  number /= 10;
  
  
 
 }
 return sumDigits;

}


public static void main(String[] args){

System.out.println(addDigits(11));








}










}
