import java.util.Objects;

public class Stock {
    private String tickerSymbol;
    private long marketCap;
    private double currentRatio;
    private int sectorId;
    private int subsectorId;

    public static String getCountry() {
        return country;
    }

    public static void setCountry(String country) {
        Stock.country = country;
    }

    public Stock(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public static String country;

    public Stock() {
    }

    public Stock(String tickerSymbol, long marketCap, double currentRatio, int sectorId, int subsectorId) {
        this.tickerSymbol = tickerSymbol;
        this.marketCap = marketCap;
        this.currentRatio = currentRatio;
        this.sectorId = sectorId;
        this.subsectorId = subsectorId;
    }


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

    @Override
    public String toString() {
        return "Stock{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", country=" + country +
                '}';
    }
    public static void printData(){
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
}
