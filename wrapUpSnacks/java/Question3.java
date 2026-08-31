public class Question3{
public static void main(String[] args){

int result = getLcm(2,4);
System.out.println(result);
}

public static int getLcm(int num1, int num2){
     
    int lcm;
    if(num1 > num2)
    lcm = num1;
    else{
    lcm = num2;
    }
    
    while(true){
    if(lcm % num1 == 0 && lcm % num2 == 0)
    return lcm;
    lcm++;
    
    }

}

}
