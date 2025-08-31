package eurekaAccounts.stocks.service;

import eurekaAccounts.stocks.dao.LookupDAO;
import eurekaAccounts.stocks.dao.StockFundamentalsDAO;
import eurekaAccounts.stocks.dao.StockPriceHistoryDAO;
import eurekaAccounts.stocks.vo.SectorVO;
import eurekaAccounts.stocks.vo.Stock;
import eurekaAccounts.stocks.vo.StockPriceHistoryDTO;
import eurekaAccounts.stocks.vo.SubSectorVO;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MarketAnyalitcsService {

    private StockFundamentalsDAO stockFundamentalsDAO;
    private LookupDAO lookupDAO ;
    private StockPriceHistoryDAO stockPriceHistoryDAO;
    public MarketAnyalitcsService(StockFundamentalsDAO stockFundamentalsDAO, LookupDAO lookupDAO, StockPriceHistoryDAO stockPriceHistoryDAO) {
        this.stockFundamentalsDAO = stockFundamentalsDAO;
        this.lookupDAO = lookupDAO;
        this.stockPriceHistoryDAO = stockPriceHistoryDAO;
    }

    public MarketAnyalitcsService(StockFundamentalsDAO stockFundamentalsDAO) {
        this.stockFundamentalsDAO = stockFundamentalsDAO;
    }

    public MarketAnyalitcsService(StockPriceHistoryDAO stockPriceHistoryDAO) {
        this.stockPriceHistoryDAO = stockPriceHistoryDAO;
    }

    public MarketAnyalitcsService(LookupDAO lookupDAO) {
        this.lookupDAO = lookupDAO;
    }



    public MarketAnyalitcsService() throws SQLException {
    }

    public ArrayList<SectorVO> getAllSectorDetails() {
        ArrayList<SectorVO> allSectors = lookupDAO.getAllSectorDetails();
        return allSectors;
    }

    public ArrayList<SubSectorVO> getAllSubSectorDetails() throws SQLException {
        ArrayList<SubSectorVO> allSubSectors = lookupDAO.getAllSubSectorDetails();
        return allSubSectors;
    }

//    public ArrayList<Stock> getAllStockFundamentals() throws SQLException {
//        ArrayList<Stock> allStockFund = stockFundamentalsDAO.getAllStockFundamentals();
//        return allStockFund;
//    }

    public String getSpecificTickerSymbol(String ticker) throws SQLException {
        ArrayList<String> specific_ticker = lookupDAO.getSpecificTickerSymbol(ticker);
        return specific_ticker.get(0);
    }

    public ArrayList<StockPriceHistoryDTO> getSpecificStockPriceHistory(String ticker, LocalDate toDate, LocalDate fromDate) throws SQLException {
        ArrayList<StockPriceHistoryDTO> priceHistorylist = stockPriceHistoryDAO.getSpecificPriceHistory(ticker,fromDate,toDate);
        return  priceHistorylist;
    }

    public void getAllHealthCareStocks() throws SQLException {
        ArrayList<Stock> allStockFundamentals = stockFundamentalsDAO.getAllStockFundamentals();

        //here only keep the health care stocks
        List<Stock> healthCareList = allStockFundamentals.stream()
                .filter(stock -> {
                    return stock.getSectorId() == 34;
                })
                .collect(Collectors.toList());
        System.out.println(healthCareList);

        long numOfHealthCare = allStockFundamentals.stream()
                .filter(sf->sf.getSectorId()==34).count();
        System.out.println("total number of health care Stocks :"+numOfHealthCare);

        List<Stock> healthStockOrderCR = allStockFundamentals.stream()
                .filter(stock -> stock.getSectorId() == 34)
                .sorted(Comparator.comparing(
                            Stock::getCurrentRatio,
                            Comparator.nullsFirst(Double::compareTo)))
                .collect(Collectors.toList());
        System.out.println("Below are sorted by currentRatio");
        System.out.println(healthCareList);
        //get list of all ticker symbols in health care
        List<String> tickersOfHealthCare = healthCareList.stream()
                .sorted(Comparator.reverseOrder())
                .map(stock -> stock.getTickerSymbol())
                .collect(Collectors.toList());
        System.out.println("list of health care tickers :"+tickersOfHealthCare);
        //get the total market cap of all health care
        Optional<Long> totalHealthMarketCap = healthCareList.stream()
                .map(Stock::getMarketCap)
                .reduce((a,b)->a+b);

        System.out.println("total marketcap of health stocks :"+totalHealthMarketCap.get());

        //=====================================================================================
        Map<Integer, List<Stock>> collect = allStockFundamentals.stream()
                .collect(Collectors.groupingBy(Stock::getSectorId));
        System.out.println(collect);
        //========================================================
        //get the best market-cap in health care
        Optional<Long> bestHealthMarketCap = healthCareList.stream()
                .map(Stock::getMarketCap)
                .reduce(Long::max);
//                .reduce((a,b)->{
//                    if(a>b){
//                        return a;
//                    }else if(a<b){
//                        return b;
//                    }else {
//                        return a;
//                    }
//                });

        System.out.println("best marketcap of health stocks :"+bestHealthMarketCap.get());
    }
}
