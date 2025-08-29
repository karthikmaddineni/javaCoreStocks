package eurekaAccounts.stocks.service;

import eurekaAccounts.stocks.dao.LookupDAO;
import eurekaAccounts.stocks.dao.StockFundamentalsDAO;
import eurekaAccounts.stocks.vo.SectorVO;
import eurekaAccounts.stocks.vo.Stock;
import eurekaAccounts.stocks.vo.SubSectorVO;

import java.sql.SQLException;
import java.util.ArrayList;

public class MarketAnyalitcsService {

    private StockFundamentalsDAO stockFundamentalsDAO = new StockFundamentalsDAO();
    private LookupDAO lookupDAO = new LookupDAO();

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

    public ArrayList<Stock> getAllStockFundamentals() throws SQLException {
        ArrayList<Stock> allStockFund = stockFundamentalsDAO.getAllStockFundamentals();
        return allStockFund;
    }


    public String getSpecificTickerSymbol(String ticker) throws SQLException {
        ArrayList<String> specific_ticker = lookupDAO.getSpecificTickerSymbol(ticker);
        return specific_ticker.get(0);
    }
}
