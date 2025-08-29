import eurekaAccounts.stocks.vo.Stock;

public class StaticPlayGround {
    public static void main(String[] args){
        Stock tslaStock = new Stock("TSLA");
        Stock.setCountry("USA");
        Stock msftStock = new Stock("MSFT");

        System.out.println(tslaStock.toString());
        System.out.println(msftStock.toString());
        Stock.setCountry("IND");
        Stock mhinStock = new Stock("MHIN");
        System.out.println(mhinStock.toString());
        Stock.printData();
    }
}
