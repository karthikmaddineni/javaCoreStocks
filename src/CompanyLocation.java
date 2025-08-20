public class CompanyLocation {
    private String tickerSymbol;
    private String Address;
    private int  Zip;

    public CompanyLocation(){}

    public CompanyLocation(String tickerSymbol, String address, int zip) {
        this.tickerSymbol = tickerSymbol;
        this.Address = address;
        this.Zip = zip;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public int getZip() {
        return Zip;
    }

    public void setZip(int zip) {
        Zip = zip;
    }

    @Override
    public String toString() {
        return "CompanyLocation{" +
                "tickerSymbol='" + tickerSymbol + '\'' +
                ", Address='" + Address + '\'' +
                ", Zip=" + Zip +
                '}';
    }
}

