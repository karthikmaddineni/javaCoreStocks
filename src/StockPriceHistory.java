public class StockPriceHistory {
    private String tickerSymbol;
    private  long tradingDate;
    private  double ClosePrice;

    public StockPriceHistory(){

    }


    public StockPriceHistory(String tickerSymbol, long tradingDate, double closePrice) {
        this.tickerSymbol = tickerSymbol;
        this.tradingDate = tradingDate;
        this.ClosePrice = closePrice;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public int getTradingDate() {
        return (int) tradingDate;
    }

    public void setTradingDate(int tradingDate) {
        this.tradingDate = tradingDate;
    }

    public double getClosePrice() {
        return ClosePrice;
    }

    public void setClosePrice(double closePrice) {
        ClosePrice = closePrice;
    }

    @Override
    public String toString() {
        return "StocksPriceHistory{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", tradingDate='" + tradingDate + '\'' +
                ", ClosePrice=" + ClosePrice +
                '}';
    }
}
