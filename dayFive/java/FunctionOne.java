
public class FunctionOne{

//1

public static int getSum(int num1,int num2){

return num1 +num2;

}


//2
public static boolean getEven(int num){

if(num % 2 == 0){

return true;

}

else{

return false;
}



}

//3
public static int getSquare(int num){

return num * num;

}

//4

public static double getFahrenheit(double celcius){

double fahrenheit = ( 9/5 * celcius ) + 32;

return fahrenheit;

}

//5

public static int getPrime(int number){

if(number % 2 == 1 ){
 
 return true;

}

else{

return false;
}

}

//8

public static int getLargest(int num1,int num2, int num3){

        largest = num1;
        
        if (num2 > largest){
        largest = num2;
        }
    
        if (num3 > largest){
        largest = num3;
        }
return largest;

}

//7

public static double getSimpleInterest(double principal, double rate, double time){

        double simpleInterest =  ( principal * rate * time) / 100;
        
return simpleInterest;

}

8

public static double getAreaOfRectangle(double length, double breath){


        double areaOfTriangle =  length * breath;
        
return areaOfTriangle;

}

//9

public static int getReverseOfNumber(int number){


   
       
        
return reverse;

}

//10

public static String getCountOfSpecialCharacter(String sentence){


    for(int index = number.length -1; index >= 0; index -- ){
    
    
    }
       
        
return ;


}


public static void main(String[] args){

int resultSum = getSum(2,2);

System.out.println(resultSum);

int resultEven = getEven(2);

System.out.println(resultEven);









}


}
