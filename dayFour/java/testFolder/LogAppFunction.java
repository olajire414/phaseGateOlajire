import java.util.Scanner;

public class LogAppFunction{

    public static double getAccountBalance(double balance){
    
    balance = 0.0;
    
    
    return balance;
    }
    
    public static double getAccountBalancAtFirstDeposit(double depositAmount){
     
    double balance = 0.0;     
    double checkBalance = balance + depositAmount ;
      
    return checkBalance;
    }
    
    
    public static double makeWithdrawal(double withdrawAmount){
    
    double balance = 1000.0;
     
    double checkBalance = balance - withdrawAmount;
      
    return checkBalance;
    }
    
    
   
   
    public static void main(String [] args){
    
    Scanner input = new Scanner(System.in);
    
    
    
    
    
    
    String welcome = """
    
    Welcome to Transaction Log App
    
    1. Deposit 
    2. Withdraw
    3. Show Transactions
    4. Exit
    
       
    """;
    
    
    System.out.println(welcome);
    
    boolean run = true;
    
    while(true){ 
    
    int menuChoice = input.nextInt();
    
    switch(menuChoice){
    
    case 1: System.out.println("Deposit");
           
            
            break;
            
    case 2: System.out.println("Withdraw");
            break;
            
    case 3: System.out.println("Show Transactions");
            break;
            
    case 4: 
       
         run = false;
        
         System.out.println("Exiting Application");
            break;
        
        
    default: System.out.println("invalid input");
            
            
    
    
    }
    
    }
    
    
    
    }
    
   

}
