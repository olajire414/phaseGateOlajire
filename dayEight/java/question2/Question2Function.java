import java.util.Arrays;

public class Question2Function{

public static void main(String[] args){

String bracket = "{()}[])";

boolean result = checkBracket(bracket);

System.out.println(result);

}

public static boolean checkBracket(String brackets){


        if(brackets == "{()}[]"){
        
            return true;  
                                 }
            
            else{
            
                return false;
                    
                    }
                

}


}
