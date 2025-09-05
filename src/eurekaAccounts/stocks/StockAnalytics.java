package eurekaAccounts.stocks;
import eurekaAccounts.stocks.dao.Codetest;
import eurekaAccounts.stocks.dao.LookupDAO;
import eurekaAccounts.stocks.dao.StockFundamentalsDAO;
import eurekaAccounts.stocks.dao.StockPriceHistoryDAO;
import eurekaAccounts.stocks.service.MarketAnyalitcsService;
import eurekaAccounts.stocks.vo.StockPriceHistoryDTO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class StockAnalytics {
    public static void main(String[] args) throws SQLException {
        LookupDAO lookupDAO = new LookupDAO();
        Codetest codetest = new Codetest();
        StockFundamentalsDAO stockFundamentalsDAO = new StockFundamentalsDAO();
        StockPriceHistoryDAO stockPriceHistoryDAO = new StockPriceHistoryDAO();
        MarketAnyalitcsService marketAnyalitcsService = new MarketAnyalitcsService(new Codetest());
//        MarketAnyalitcsService marketAnyalitcsService1 = new MarketAnyalitcsService(lookupDAO);
//        ArrayList<SectorVO> allSectors = marketAnyalitcsService.getAllSectorDetails();
//        System.out.println(allSectors);
////
//         ArrayList<SubSectorVO> allSubSectors = marketAnyalitcsService.getAllSubSectorDetails();
//         System.out.println(allSubSectors);

//        ArrayList<Stock> allStockFund = marketAnyalitcsService.getAllStockFundamentals();
//        allStockFund.sort(Comparator.comparing(Stock::getSectorId).reversed()
//                                    .thenComparing(Stock::getMarketCap).reversed()
//                                    .thenComparing(Stock::getCurrentRatio)
//                                    .thenComparing(Stock::getTickerSymbol));
//        System.out.println(allStockFund);
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a ticker Symbol");
//        String ticker_sym = sc.nextLine();
//        String specific_ticker = marketAnyalitcsService.getSpecificTickerSymbol(ticker_sym);
//        System.out.println(specific_ticker);


        //A end to end flow to get a specific stock price history in a given time frame
        ArrayList<StockPriceHistoryDTO> priceHistoryList = marketAnyalitcsService.getSpecificStockPriceHistory("AAPL", LocalDate.now(),LocalDate.now().minusYears(5));
        System.out.println(priceHistoryList);

        //get blueChip stocks and their count
        //market-cap>=100B
        //marketAnyalitcsService.getBlueChipStock();
        //get stocks whose stock is b/w 100M and 10B
        //marketAnyalitcsService.get100Band10B();
        //for each sector we need stocks count
        //health:150
        //tech:137
        //marketAnyalitcsService.numberStockInEachSector();
        //not using to map
        marketAnyalitcsService.getSectorStockCount();
        //for each subsector get totalMarketCap
        marketAnyalitcsService.getSubSectorsTotalMarketCap();
        //calculate avg marketcap for each sector
        marketAnyalitcsService.getAvgMKCforEachSector();
        //in sf get the count of stocks, whose current ratio is null
        marketAnyalitcsService.getStocksWhoseCRisNull();
    }

    public static class AsgmtTSPH {
        public static void main(String[] args) {
            StockPriceHistoryDTO stockPriceHistoryDTO =new StockPriceHistoryDTO();
        }
    }
}
