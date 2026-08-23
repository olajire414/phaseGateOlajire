import java.util.Scanner;
public class MbtiTest{ 
public static void main(String[] args){

Scanner input = new Scanner(System.in);

System.out.println("What's your name?");

String name = input.nextLine();

System.out.println("Instruction Pick A for Yes, B for No ?");

String [] questions ={

"1. You regularly make new friends? ", "2. You enjoy exploring unfamiliar ideas and viewpoints?", "3. You are not easily swayed by emotional arguments? ",

"4. You struggle with deadlines.?", "5. You rarely feel insecure? ","6. You avoid making phone calls?", "7. You enjoy debating ethical dilemmas? ",

"8. You prioritize being sensitive over being completely honest?", "9. You regularly make new friendsYour living and working spaces are clean and organized.? ",

"10. You often feel overwhelmed.?", "11. You enjoy participating in team-based activities? ", "12. You enjoy experimenting with new and untested approaches?", 

"13. You prioritize facts over people’s feelings when determining a course of action? ",

"14. You often allow the day to unfold without any schedule at all?","15. You rarely worry about whether you make a good impression on people you meet? ",

"16. You feel comfortable just walking up to someone you find interesting and striking up a conversation?", "17. You are not too interested in discussions about various interpretations of creative works? ",

"18. People’s stories and emotions speak louder to you than numbers or data?","19. You actively seek out new experiences and knowledge areas to explore? ",

"20. You are prone to worrying that things will take a turn for the worse?"

} ;

    for(int index = 0; index < questions.length; index++){
        
    System.out.println(questions[index]);
           
                                                                 }
    
    
                                                                                



}

}
