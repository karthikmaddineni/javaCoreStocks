package eurekaAccounts.stocks;

import eurekaAccounts.stocks.dao.StockFundamentalsDAO;
import eurekaAccounts.stocks.service.MarketAnyalitcsService;

import java.sql.SQLException;

public class StockApplication {
    public static void main(String[] args) throws SQLException {
        //get all health care stock fundamentals
        StockFundamentalsDAO stockFundamentalsDAO =new StockFundamentalsDAO();
        MarketAnyalitcsService marketAnyalitcsService = new MarketAnyalitcsService(stockFundamentalsDAO);
        marketAnyalitcsService.getAllHealthCareStocks();
    }
}
