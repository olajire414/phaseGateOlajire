public class Question8{
public static void main(String[] args){
 boolean result = checkStrongNumber(1);
 System.out.println(result);
}

public static boolean checkStrongNumber(int number){
    
    if(number <= 0){
    return false;
    }
    
    int givenNum = number;
    int sum = 0;
    
    while(number > 0){
    int digit = number % 10;
    int factorial = 1;
    
    for(int index = 1; index <= digit; index++){
    factorial *= index;
    
    }
    sum += factorial;
    number /= 10;
    }
    
    return sum == givenNum;
}

}

