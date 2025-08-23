package eurekaAccounts;

import java.math.BigDecimal;

public class AccountsPlayGround {
    public static void main(String args[]){
        CheckingsAccount account1C = new CheckingsAccount("1234567",new BigDecimal(120));
        SavingsAccount account2S = new SavingsAccount("1234567",new BigDecimal(220));
        Accounts accounts3 = new Accounts("1232122",new BigDecimal(2312.2312)) {
            @Override
            public void printAccountDetails() {

            }
        };
        //with checkings
        account1C.printAccountDetails();
        System.out.println("\t");
        account1C.debit(new BigDecimal(20));
        System.out.println("\t");
        account1C.printAccountDetails();
        System.out.println("\t");
        account2S.printAccountDetails();
        System.out.println("\t");
        account2S.credit(new BigDecimal(100));
        account2S.interestAmount();
    }
}
