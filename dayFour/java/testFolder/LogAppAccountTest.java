import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LogAppAccountTest{

    @Test
    
    public void testThatAccountBalanceIsEqualZero(){
       
    double balance = 0.0;
       
    double actualBalance = LogAppFunction.getAccountBalance(balance);
    
    double expectedBalance = 0.0;
    
    assertEquals(expectedBalance,actualBalance);
    
       
    }
    
    
    @Test
    
    public void testThatIDepositedAndItReflectedForTheFirstTime(){
    
    double depositAmount = 1000.0;
    
    double balance = 0.0;
    
    double accountBalance = balance + depositAmount;
    
    double actualAmount = LogAppFunction.getAccountBalancAtFirstDeposit(depositAmount);
    
    double expectedAmount = 1000.0;
    
    assertEquals(expectedAmount,actualAmount);
    

}

    @Test
    
    public void testThatFirstWithDrawalIsSuccessful(){  
    
    double withdrawalAmount = 500.0;
    
    double balance = 1000.0;
    
    double accountBalance = balance - withdrawalAmount;
    
    double actualWithdrawal = LogAppFunction.makeWithdrawal(withdrawalAmount);
    
    double expectedWithdrawal= 500.0;
    
    assertEquals(expectedWithdrawal,actualWithdrawal);
    

}









}

//javac -cp "junit-platform-console-standalone-1.11.0.jar:out" -d out TestFile.java CodeFile.java

//ava -cp "junit-platform-console-standalone-1.11.0.jar:out" org.junit.platform.console.ConsoleLauncher --scan-class-path
