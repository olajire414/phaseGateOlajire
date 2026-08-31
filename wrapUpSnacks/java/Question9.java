public class Question9{
public static void main(String[] args){
 printLeapYears(2025);
}

public static void printLeapYears(int number){
    int counter = 0;
for(int year = 1900; year <= number; year++ ){
    
if( year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)  ){
System.out.print(year + " ");
}
   
            }
      
}

}

