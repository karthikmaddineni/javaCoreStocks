import eurekaAccounts.stocks.vo.Stock;

public class StocksPlayGround {
    public static void main(String[] args) {
        Stock sampleStock = new Stock("TSLA");
        randomInvestAdvice(sampleStock);
        switchIvestAdvice(sampleStock);
        double random = Math.random();
        String output = random>=50 ? "YES" : "NO";
        System.out.println(output);
    }

    private static void switchIvestAdvice(Stock sampleStock) {
        switch (sampleStock.getTickerSymbol()){
            case "TSLA":
                System.out.println("sell it"); break;
            case "MSFT":
                System.out.println("Hold it"); break;
            case "NVDA":
                System.out.println("Buy"); break;
            default:
                System.out.println("UnStable market");
        }
    }

    private static void randomInvestAdvice(Stock sampleStock) {
        if(sampleStock.getTickerSymbol().equalsIgnoreCase("tsla")){
            System.out.println("Sell It");
        } else if (sampleStock.getTickerSymbol().equalsIgnoreCase("msft")) {
            System.out.println("Hold it");
        } else if (sampleStock.getTickerSymbol().equalsIgnoreCase("nvda")) {
            System.out.println("Buy more");
        }else System.out.println("Not stable market");
    }

}
