public class Question6{
public static void main(String[] args){
getArmstrongNumberFrom1To1000(1000);


}   
public static void getArmstrongNumberFrom1To1000(int num){
   for(int index = 1; index <= num; index++){ 
    
    int temp = index;
    int sum = 0;     
   int numLength = String.valueOf(index).length();
                                 
   while(temp != 0 ){   
   int digit = temp % 10;
   
   sum += (int)Math.pow(digit,numLength); 
   temp /= 10;           
    }  
    
   if(sum == index){ 
   System.out.print(index + " "); 
                        }
            
                        }  
}

}
