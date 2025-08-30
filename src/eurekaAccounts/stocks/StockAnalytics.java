package eurekaAccounts.stocks;
import eurekaAccounts.stocks.service.MarketAnyalitcsService;
import eurekaAccounts.stocks.vo.SectorVO;
import eurekaAccounts.stocks.vo.Stock;
import eurekaAccounts.stocks.vo.SubSectorVO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class StockAnalytics {
    public static void main(String[] args) throws SQLException {
        MarketAnyalitcsService marketAnyalitcsService = new MarketAnyalitcsService();
//        ArrayList<SectorVO> allSectors = marketAnyalitcsService.getAllSectorDetails();
//        System.out.println(allSectors);
////
//         ArrayList<SubSectorVO> allSubSectors = marketAnyalitcsService.getAllSubSectorDetails();
//         System.out.println(allSubSectors);

        ArrayList<Stock> allStockFund = marketAnyalitcsService.getAllStockFundamentals();
        allStockFund.sort(Comparator.comparing(Stock::getSectorId).reversed()
                                    .thenComparing(Stock::getMarketCap).reversed()
                                    .thenComparing(Stock::getCurrentRatio)
                                    .thenComparing(Stock::getTickerSymbol));
        System.out.println(allStockFund);
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a ticker Symbol");
//        String ticker_sym = sc.nextLine();
//        String specific_ticker = marketAnyalitcsService.getSpecificTickerSymbol(ticker_sym);
//        System.out.println(specific_ticker);

    }
}
