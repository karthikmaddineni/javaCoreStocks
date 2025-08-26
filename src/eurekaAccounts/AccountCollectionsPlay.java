package eurekaAccounts;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class AccountCollectionsPlay {
    public static void main(String[] args) {
        ArrayList<Accounts> accountsList = new ArrayList<>();
        CheckingsAccount chckAcc1 =  new CheckingsAccount("12345",new BigDecimal("1234"));
        CheckingsAccount chckAcc2 =  new CheckingsAccount("12346",new BigDecimal("1235"));
        accountsList.add(chckAcc1);
        accountsList.add(chckAcc2);
        SavingsAccount savAcc1 =  new SavingsAccount("23456", new BigDecimal("23456"));
        SavingsAccount savAcc2 =  new SavingsAccount("23457", new BigDecimal("23457"));
        accountsList.add(savAcc1);
        accountsList.add(savAcc2);
        accountsList.add(new SavingsAccount("23458",new BigDecimal("23458")));
        accountsList.add(new SavingsAccount("23459",new BigDecimal("23459")));
//        System.out.println(accountsList);
//        System.out.println("Is it true :"+accountsList.contains(new CheckingsAccount("12345",new BigDecimal("1234"))));
//        System.out.println("Does Checking Exist : "+accountsList.contains(chckAcc1));
//        //=========================================================================================
        ArrayList<CheckingsAccount> chckAcc = new ArrayList<>(Arrays.asList(chckAcc1,chckAcc2));
        ArrayList<SavingsAccount> savAcc = new ArrayList<>(Arrays.asList(savAcc1,savAcc2));
        System.out.println("Total Bal of AccountList is : "+AccountsPlayGround.calculateTotalBal(accountsList));
        System.out.println("Total Bal of ChckAcc is : "+AccountsPlayGround.calculateTotalBal(chckAcc));
        System.out.println("Total Bal of SavAcc is : "+AccountsPlayGround.calculateTotalBal(savAcc));



    }
}
