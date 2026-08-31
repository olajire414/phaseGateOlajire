public class Question7{
public static void main(String[] args){
getPerfectNumberFrom1To1000(1000);


}   
public static void getPerfectNumberFrom1To1000(int num){
        
        
   for(int index = 1; index <= num; index++){ 
         int factor = 1;
         int sum = 0;                                  
         while( factor < index){
         
         if(index % factor == 0){
         sum += factor;         
         }     
         factor++;         
                                            }         
         if(sum == index && index > 1){ 
             System.out.print(index + " ");     
         }
                                            
         }
       
}

}

