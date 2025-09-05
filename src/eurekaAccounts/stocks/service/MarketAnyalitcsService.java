package eurekaAccounts.stocks.service;

import eurekaAccounts.stocks.dao.Codetest;
import eurekaAccounts.stocks.dao.LookupDAO;
import eurekaAccounts.stocks.dao.StockFundamentalsDAO;
import eurekaAccounts.stocks.dao.StockPriceHistoryDAO;
import eurekaAccounts.stocks.vo.*;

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
    private Codetest codetest;
    public MarketAnyalitcsService(StockFundamentalsDAO stockFundamentalsDAO, LookupDAO lookupDAO, StockPriceHistoryDAO stockPriceHistoryDAO, Codetest codetest) {
        this.stockFundamentalsDAO = stockFundamentalsDAO;
        this.lookupDAO = lookupDAO;
        this.stockPriceHistoryDAO = stockPriceHistoryDAO;
        this.codetest = codetest;
    }
    public MarketAnyalitcsService(Codetest codetest) {
        this.codetest = codetest;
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



    public ArrayList<SectorVO> getAllSectorDetails() {
        ArrayList<SectorVO> allSectors = lookupDAO.getAllSectorDetails();
        return allSectors;
    }

    public ArrayList<SubSectorVO> getAllSubSectorDetails() throws SQLException {
        ArrayList<SubSectorVO> allSubSectors = lookupDAO.getAllSubSectorDetails();
        return allSubSectors;
    }

    public ArrayList<Stock> getAllStockFundamentals() throws SQLException {
        ArrayList<Stock> allStockFund = stockFundamentalsDAO.getAllStockFundamentals();
        return allStockFund;
    }

//    public ArrayList<StockPriceHistoryDTO> getSpecificTickerSymbol(String ticker) throws SQLException {
//        ArrayList<String> specific_ticker = lookupDAO.getSpecificTickerSymbol(ticker);
//        specific_ticker.stream().collect(Collectors.groupingBy(st->{
//
//        }));
//        return specific_ticker;
//    }

    public ArrayList<StockPriceHistoryDTO> getSpecificStockPriceHistory(String ticker, LocalDate toDate, LocalDate fromDate) throws SQLException {
        ArrayList<StockPriceHistoryDTO> priceHistorylist = stockPriceHistoryDAO.getSpecificPriceHistory(ticker,fromDate,toDate);
        //this hashMap is used to store {year:lowPrice}
        Map<Integer,BigDecimal> finalLow = new HashMap<>();
        //this map is used to year year-wise
        Map<Integer, List<StockPriceHistoryDTO>> yearWiseMap = priceHistorylist.stream().collect(Collectors.groupingBy(spht -> spht.getTradingDate().getYear()));
        yearWiseMap.forEach((year,Historylist)->{
            Optional<BigDecimal> lowClosePrice = Historylist.stream().map(StockPriceHistoryDTO::getClosePrice).reduce(BigDecimal::min);

            BigDecimal lowClose = lowClosePrice.orElse(new BigDecimal(0));
            finalLow.put(year,lowClose);

        });
        System.out.println(finalLow);
        return  null;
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

    public void getBlueChipStock() throws SQLException {
        ArrayList<Stock> stocks = StockFundamentalsDAO.getAllStockFundamentals();
        List<Stock> collect = stocks.stream().filter(stock ->
                stock.getMarketCap() > 1000000000).sorted().collect(Collectors.toList());
//        System.out.println(collect);
//        System.out.println(collect.stream().count());
    }

    public void get100Band10B() throws SQLException {
        ArrayList<Stock> stockss = StockFundamentalsDAO.getAllStockFundamentals();

        stockss.stream().filter((stock->stock.getMarketCap()<=1000000000 && stock.getMarketCap()>=100000000)).sorted().collect(Collectors.toList());
//        System.out.println(stockss);
//        System.out.println(stockss.stream().count());
    }

    public void numberStockInEachSector() throws SQLException {
//        ArrayList<Stock> stockssss = StockFundamentalsDAO.getAllStockFundamentals();
//        List<SectorVO> allSectorDetails =new SectorVO();
//        Map<Integer, List<Stock>> sectorList = stockssss.stream().collect(Collectors.groupingBy(Stock::getSectorId));
//        Map<Integer, String> mapSectors = stockssss.stream().collect(Collectors.toMap(sectorVo -> sectorVo.getSectorId(), SectorVO::getSectorName));
//
//System.out.println(sectorList);
    }

    public void getSectorStockCount() throws SQLException {
        List<SectorVO> allSectorDetails = lookupDAO.getAllSectorDetails();
        ArrayList<Stock> stockssss = stockFundamentalsDAO.getAllStockFundamentals();

        Map<Integer,String> sectorMap = allSectorDetails.stream().collect(Collectors.toMap(sectorVO -> sectorVO.getSectorId(), SectorVO::getSectorName));

        Map<String,Long> finalOutPut = new HashMap<>();

        stockssss.forEach(stockFundamentalsDAO->{
            String sectorName = sectorMap.get(stockFundamentalsDAO.getSectorId());
            Long aLong = finalOutPut.computeIfAbsent(sectorName, key -> 0L)+1;
            finalOutPut.put(sectorName,aLong);
        });
        System.out.println(finalOutPut);

    }

    public void getSubSectorsTotalMarketCap() throws SQLException {
        ArrayList<SubSectorVO> allSubSectorDetails = lookupDAO.getAllSubSectorDetails();
        ArrayList<Stock> allstockssss = stockFundamentalsDAO.getAllStockFundamentals();
        Map<Integer,String> sectorMap = allSubSectorDetails.stream().collect(Collectors.toMap(SubSectorVO::getSubSectorId, SubSectorVO::getSubSectorName));
        Map<Integer, List<Stock>> stocksbySectorID = allstockssss.stream().collect(Collectors.groupingBy(Stock::getSubsectorId));
        Map<String,Long> finalOutPut = new HashMap<>();
        stocksbySectorID.forEach((subsectorID,stockFundLiST)->{
            Optional<Long> totalMKC = stockFundLiST.stream().map(Stock::getMarketCap).reduce(Long::sum);

            String subSectorNAme=sectorMap.get(subsectorID);
            finalOutPut.put(subSectorNAme,totalMKC.orElse(0L));

        });
        System.out.println(finalOutPut);
    }
    public void getAvgMKCforEachSector() throws SQLException {
        ArrayList<SectorVO> allSectorDetails = lookupDAO.getAllSectorDetails();
        ArrayList<Stock> allStockDetails = stockFundamentalsDAO.getAllStockFundamentals();
        Map<Integer,String> sectorMap = allSectorDetails.stream().collect(Collectors.toMap(SectorVO::getSectorId, SectorVO::getSectorName));
        Map<Integer, List<Stock>> stocksbySectorID = allStockDetails.stream().collect(Collectors.groupingBy(Stock::getSectorId));
        Map<String,Long> finalOutPut = new HashMap<>();
        stocksbySectorID.forEach((sectorID,StcokMKC)->{
            Optional<Long> totalMKC = StcokMKC.stream().map(Stock::getMarketCap).reduce(Long::sum);
            long numOfStocks=StcokMKC.stream().count();
            String SectorNAme=sectorMap.get(sectorID);
            finalOutPut.put(SectorNAme,totalMKC.orElse(0L)/numOfStocks);
        });
        System.out.println(finalOutPut);
    }

    public void getStocksWhoseCRisNull() throws SQLException {
        ArrayList<Stock> allStockDetails = stockFundamentalsDAO.getAllStockFundamentals();
        List<Stock> nullStocks = allStockDetails.stream().filter(stock -> stock.getCurrentRatio() > 0.0).collect(Collectors.toList());
        Optional<Long> findFirst = allStockDetails.stream().map(Stock::getMarketCap).sorted(Comparator.reverseOrder()).findFirst();
        Optional<Stock> findSFirst = allStockDetails.stream().sorted().findFirst();
        List<Stock> findLFirst = allStockDetails.stream().sorted(Comparator.reverseOrder()).limit(5).collect(Collectors.toList());
        System.out.println(findFirst);
        //System.out.println(nullStocks);
        System.out.println(findSFirst);
        System.out.println(findLFirst);
    }

    public ArrayList<CompanyLocation> getCompanyLocations() throws SQLException {
        ArrayList<CompanyLocation> companyLocations = codetest.getCompanyLocations();
        return companyLocations;
    }

    public void getMkcByState() throws SQLException {
        ArrayList<Stock> stockFundamentals = getAllStockFundamentals();
        ArrayList<CompanyLocation> companyLocationsList = getCompanyLocations();
        Map<String,List<CompanyLocation>> tickerCpByState = companyLocationsList.stream()
                .collect(Collectors.groupingBy(CompanyLocation::getState));

        Map<String,Long> tickerAndMkc = stockFundamentals.stream()
                .collect(Collectors.toMap(Stock::getTickerSymbol,Stock::getMarketCap));
        //System.out.println(tickerAndMkc);
        System.out.println(tickerCpByState);

        
    }
//    public ArrayList<StockPriceHistoryDAO> getGetSpecificTickerSHPastF(String ticker) {
//        ArrayList<StockPriceHistoryDAO> specificTickerHistory = StockPriceHistoryDAO.getSpecificTickerSymbol(ticker);
//        return specificTickerHistory;
//  }
}
