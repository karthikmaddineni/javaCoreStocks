package eurekaAccounts.stocks;

import eurekaAccounts.stocks.dao.Codetest;
import eurekaAccounts.stocks.dao.StockFundamentalsDAO;
import eurekaAccounts.stocks.service.MarketAnyalitcsService;

import java.sql.SQLException;

public class StockApplication {
    public static void main(String[] args) throws SQLException {
        //get all health care stock fundamentals
        Codetest codetest = new Codetest();
        StockFundamentalsDAO stockFundamentalsDAO =new StockFundamentalsDAO();
        MarketAnyalitcsService marketAnyalitcsService = new MarketAnyalitcsService(codetest);

        MarketAnyalitcsService marketAnyalitcsService1 = new MarketAnyalitcsService(codetest);
        //marketAnyalitcsService.getAllHealthCareStocks();

        marketAnyalitcsService1.getCompanyLocations();
        marketAnyalitcsService.getMkcByState();
    }
}
