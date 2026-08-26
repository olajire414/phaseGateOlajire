public class Question3{
public static void main(String[] args){




}

public static boolean checkDistinctDigits(int [] numbers){

    int counter = 0;

for(int index = 0; index < numbers.length; index++){

    for(int index2 = index + 1; index2 < numbers.length; index2++){
    if(numbers[index] == numbers[index2] ) counter += 1;
           
                                            }
                            break;
                                            }
    if(counter > 0){
        return true;
    }
    else{
    return false;
    }


                            }

}
