package eurekaAccounts.stocks.dao;

import eurekaAccounts.stocks.vo.Stock;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.SQLException;
import java.util.ArrayList;

public class StockFundamentalsDAO extends BaseDAO{
    public StockFundamentalsDAO() throws SQLException {
    }

    public static ArrayList<Stock> getAllStockFundamentals() throws SQLException {
        String sqlQurey = """
                select
                    *
                    from
                        endeavour.stock_fundamentals sf
                    --where sf.ticker_symbol in ('TSLA','MSFT','NVDA')
                """;

        ArrayList<Stock> allStockFundamentals = new ArrayList<>();
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            Stock stock = new Stock(resultSet.getString("ticker_symbol"),resultSet.getLong("market_cap"),resultSet.getDouble("current_ratio"),resultSet.getInt("sector_id"),resultSet.getInt("subsector_id"));
            allStockFundamentals.add(stock);
        }
        return allStockFundamentals;
    }
}
