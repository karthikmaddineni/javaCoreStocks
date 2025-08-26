package eurekaAccounts;

import java.math.BigDecimal;
import java.util.ArrayList;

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
        //the below one is after overiding toString()
        System.out.println(account2S);
        System.out.println(account1C);

        Accounts savingAcc4 = new SavingsAccount("1234",new BigDecimal(123423));

        Accounts[] accountArray = new Accounts[4];
        accountArray[0]=account1C;
        accountArray[1]=account2S;
        accountArray[2]=accounts3;
        accountArray[3]=savingAcc4;

        BigDecimal totalAccBal = totalAccBalanaceCal(accountArray);
        System.out.println(totalAccBal);

        int k =0;
        int i =0;
        while(i<10){
            System.out.println("value of i is :"+i);
            i++;
        }
        do{
            System.out.println("value of i is :"+i);
            i++;
        }while (i<10);
        if(i==10){
            System.out.println("value of i is 10");
        }else{
            System.out.println("value of i is "+i);
        }

    }

    private static BigDecimal totalAccBalanaceCal(Accounts[] accountArray) {
        BigDecimal total_bal = BigDecimal.ZERO;
        for(Accounts curentAcc:accountArray){
            boolean accTest = curentAcc instanceof SavingsAccount savingsAccount;
            System.out.println("is it an savingsacc : "+accTest);
            total_bal =total_bal.add(curentAcc.getAccountBalance());
        }
        return total_bal;
    }
    public static BigDecimal calculateTotalBal(ArrayList<? extends Accounts> accountsList){
        BigDecimal total_bal=BigDecimal.ZERO;
        for(Accounts curentAcc:accountsList){
            boolean accTest = curentAcc instanceof SavingsAccount savingsAccount;
//            System.out.println("is it an savingsacc : "+accTest);
            total_bal =total_bal.add(curentAcc.getAccountBalance());
        }
        return total_bal;
    }
    public static BigDecimal calculateTotalBal01(ArrayList<? extends Accounts> accountsList){
        BigDecimal total_bal=BigDecimal.ZERO;
        for(Accounts curentAcc:accountsList){
            boolean accTest = curentAcc instanceof SavingsAccount savingsAccount;
//            System.out.println("is it an savingsacc : "+accTest);
            total_bal =total_bal.add(curentAcc.getAccountBalance());
        }
        return total_bal;
    }
}
