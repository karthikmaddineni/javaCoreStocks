import java.sql.SQLOutput;
public class Assignment_01 {
    public static void main(String[] args) {

        SubSectorLookup subSectorLookup = new SubSectorLookup();
        subSectorLookup.setSubSectorName("Pharma");
        subSectorLookup.setSectorId(43);
        System.out.println("Displaying Subsectorlookup deatils :" + subSectorLookup);
        System.out.println("Displaying get :"+ subSectorLookup.getSubSectorName());

        CompanyLocation Location = new CompanyLocation();
        Location.setTickerSymbol("AAPL");
        Location.setAddress("Seatle");
        Location.setZip(45419);
        System.out.println("Displaying Companylocation deatils :" + Location);

        StockPriceHistory StocksPriceHistory = new StockPriceHistory();
        StocksPriceHistory.setTickerSymbol("TSLA");
        StocksPriceHistory.setTradingDate(2025);
        StocksPriceHistory.setClosePrice(34.4842222);
        System.out.println("Displaying Stockpricehistory deatils :" + StocksPriceHistory);

        Sector sc= new Sector();
        sc.setSectorId(45);
        sc.setSectorName("Electrical");
        System.out.println("Displaying sector deatils :" + sc);
    }
}

