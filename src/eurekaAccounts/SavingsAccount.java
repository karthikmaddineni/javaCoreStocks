package eurekaAccounts;

import java.math.BigDecimal;

public class SavingsAccount extends Accounts{

    public static BigDecimal APR = new BigDecimal(10.0);

    public SavingsAccount(String accountNumber, BigDecimal accountBalance) {
        super(accountNumber, accountBalance);
    }

    @Override//annotations
    public void printAccountDetails() {
        System.out.println("Account Number : "+getAccountNumber()+"\n"+
                "Account balance : "+getAccountBalance()+"\n"+
                "APR :"+APR);

    }
    @Override
    public BigDecimal credit(BigDecimal credit){
        BigDecimal rate = credit.multiply(APR.multiply(new BigDecimal(0.12)));
        System.out.println("APR amount : "+rate);
        System.out.println("Loan Approved Amount: "+credit);
        System.out.println("Amount needed to repay Total : "+credit.add(rate));
        setAccountBalance(getAccountBalance().add(credit));
        return getAccountBalance();
    }
    public BigDecimal interestAmount(){
        return getAccountBalance().multiply(new BigDecimal(10)).divide(new BigDecimal(100));
    }

}
