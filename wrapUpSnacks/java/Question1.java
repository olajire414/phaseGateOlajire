public class Question1{
public static void main(String[] args){
 int result = getFactorial(10);
 System.out.println(result);
}

public static int getFactorial(int number){
    int index = number;
    if(number <= 0){
    return 0;
    }
    else{
    
    int factorial = 1;
    for(; index >= 1 ; index--)
        factorial *= index;
                  
    return factorial;
    
    }




}

}


