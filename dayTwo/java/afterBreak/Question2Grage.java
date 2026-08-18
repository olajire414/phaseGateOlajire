public class Question2Grade{

public static char letterGrade(char score1,char score2,char score3){

 int averageScore = ( score1 + score2 + score3)/3;
 
 if (averageScore <= 90 && averageScore >= 100){
 
    return 'A';
 }
 
 else if (averageScore <= 80 && averageScore < 90){
 
    return 'B';
 }


else if (averageScore <= 70 && averageScore < 80){
 
    return 'C';
 }

else if (averageScore <= 60 && averageScore < 70){
 
    return 'D';
 }
 
 else if (averageScore <= 0 && averageScore < 60){
 
    return 'B';
 }
 
 else {
 System.out.println("invalid input")
 
 
 }
 
 public static void main(String[] args){
 
 System.out.println(letterGrade(40,20,87));
 
 
 }














}











}
