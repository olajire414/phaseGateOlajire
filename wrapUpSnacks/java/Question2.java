public class Question2{
public static void main(String[] args){

int gcd =  getGcdivisorOfTwoNumbers(12,16);
System.out.println(gcd);

}
                                                
public static int getGcdivisorOfTwoNumbers(int num1,int num2){
    int  possibleDivisor = 1; 
    int  factor = 2;
     
        while (factor <= num1 && factor <= num2) {
         if (num1 % factor == 0 && num2 % factor == 0)
            possibleDivisor = factor;
                factor++;
        }
return possibleDivisor ;
}
}

    
    
   

