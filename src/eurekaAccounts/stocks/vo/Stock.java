package eurekaAccounts.stocks.vo;

import java.util.Objects;
//below is class declaration
public class Stock implements Comparable<Stock> {
    //below are variabe declarations, using private will add more saftey to variables
    private String tickerSymbol;
    private long marketCap;
    private double currentRatio;
    private int sectorId;
    private int subsectorId;
    public static String country;

    //by making a varible static, it means every object of that class will have the same value of that variable eg: country = USA
    //then every stock will have that country= USA only,....
    //getter for country
    public static String getCountry() {
        return country;
    }

    //setter for country
    public static void setCountry(String country) {
        Stock.country = country;
    }

    //this is the constructor for eurekaAccounts.stocks.vo.Stock with only one param=tick_symbol
    public Stock(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    //one more constr. with no-params
    public Stock() {
    }

    //one more constr. with all params
    public Stock(String tickerSymbol, long marketCap, double currentRatio, int sectorId, int subsectorId) {
        this.tickerSymbol = tickerSymbol;
        this.marketCap = marketCap;
        this.currentRatio = currentRatio;
        this.sectorId = sectorId;
        this.subsectorId = subsectorId;
    }

    //getters and setters for remaining non-static variables
    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public long getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(long marketCap) {
        this.marketCap = marketCap;
    }

    public double getCurrentRatio() {
        return currentRatio;
    }

    public void setCurrentRatio(double currentRatio) {
        this.currentRatio = currentRatio;
    }

    public int getSectorId() {
        return sectorId;
    }

    public void setSectorId(int sectorId) {
        this.sectorId = sectorId;
    }

    public int getSubsectorId() {
        return subsectorId;
    }

    public void setSubsectorId(int subsectorId) {
        this.subsectorId = subsectorId;
    }
    //overriding toString() method to print eurekaAccounts.stocks.vo.Stock values if not it referces to referenec to that object calling not the actual object
//    @Override
//    public String toString() {
//        return "eurekaAccounts.stocks.vo.Stock{" +
//                "tickerSymbol='" + tickerSymbol + '\'' +
//                ", country=" + country +
//                '}';
//    }

    @Override
    public String toString() {
        return "eurekaAccounts.stocks.vo.Stock{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", marketCap=" + marketCap +
                ", currentRatio=" + currentRatio +
                ", sectorId=" + sectorId +
                ", subsectorId=" + subsectorId +
                '}' + '\n';
    }

    public static void printData() {
        System.out.println(country);
        System.out.println();
        //from static method we can't access non-static method/objects it causes amibiguity
    }

    static {
        System.out.println("From static code block");
    }

    static {
        System.out.println("From Static 2");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Stock stock = (Stock) o;
        return Objects.equals(tickerSymbol, stock.tickerSymbol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tickerSymbol);
    }


    @Override
    public int compareTo(Stock o) {
        if(o.getCurrentRatio() == this.getCurrentRatio()){
            return 0;
        }else if(o.getCurrentRatio() > this.getCurrentRatio()){
            return -1;
        }
        return 1;
    }
}
