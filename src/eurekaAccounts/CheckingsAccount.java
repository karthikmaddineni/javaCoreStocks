package eurekaAccounts;

import java.math.BigDecimal;

public class CheckingsAccount extends Accounts {
    private static BigDecimal cashback = new BigDecimal(2.0);

    public CheckingsAccount(String accountNumber, BigDecimal accountBalance) {
        super(accountNumber, accountBalance);
    }


    @Override
    public void printAccountDetails() {
        System.out.println("Account Number : "+getAccountNumber()+"\n"+
                           "Account balance : "+getAccountBalance()+"\n"+
                            "Cash Back :"+cashback);
    }
    @Override
    public BigDecimal debit(BigDecimal deduct){
        BigDecimal temp = deduct.multiply(cashback).divide(new BigDecimal(100));
        System.out.println("Cashback amount is :" +temp);
        setAccountBalance(getAccountBalance().subtract(deduct).add(temp));
        return getAccountBalance();
    }



    @Override
    public String toString() {
        return "CheckingsAccount{}"+
                "AccNum : "+getAccountNumber()+'\''
                +"AccBal : "+getAccountBalance()+"\n";
    }
}
