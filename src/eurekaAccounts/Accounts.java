package eurekaAccounts;
import java.math.BigDecimal;
public abstract class Accounts {
    private String accountNumber;
    private BigDecimal accountBalance;

    public Accounts(String accountNumber,BigDecimal accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }


    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public BigDecimal getAccountBalance() {
        return accountBalance;
    }
    public void setAccountBalance(BigDecimal accountBalance) {
        this.accountBalance = accountBalance;
    }
    //methods
    public BigDecimal debit(BigDecimal deduct){
        setAccountBalance(accountBalance.subtract(deduct));
        return accountBalance;
    }
    //methods
    public BigDecimal credit(BigDecimal credit){
        setAccountBalance(accountBalance.add(credit));
        return accountBalance;
    }

    @Override
    public String toString() {
        return "Accounts{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountBalance=" + accountBalance +"\n"+
                '}';
    }

    public abstract void printAccountDetails();//this is abstrsct method so we dont need body to write
}
