public class Question10{
public static void main(String[] args){
 countLeapYears(2025);
}

public static void countLeapYears(int number){
    int counter = 0;
for(int year = 1900; year <= number; year++ ){
    
if( year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)  ){
    counter += 1;
            }
   
                    }
    System.out.println("Number of leap year: " + counter);  
}

}

