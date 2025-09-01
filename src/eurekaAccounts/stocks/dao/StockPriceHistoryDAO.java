package eurekaAccounts.stocks.dao;

import eurekaAccounts.stocks.vo.StockPriceHistoryDTO;
import eurekaAccounts.stocks.vo.SubSectorVO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class StockPriceHistoryDAO extends BaseDAO{
    public StockPriceHistoryDAO() throws SQLException {
    }

    public static ArrayList<StockPriceHistoryDAO> getSpecificTickerSymbol(String ticker) throws SQLException {
        String sqlQurey= """
                select
                    *
                    from
                        endeavour.stocks_price_history sph
                    where
                        sph.ticker_symbol = ?
                    and 
                        sph.trading_date between ? and ?
                """;
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        preparedStatement.setString(1,ticker);
        LocalDate today=LocalDate.now();
        //preparedStatement.setDate(2,today);

        return null;
    }

    public ArrayList<StockPriceHistoryDTO> getSpecificPriceHistory(String ticker, LocalDate fromDate, LocalDate toDate) throws SQLException {
        String sqlQurey= """
                select 
                    *
                    from 
                        endeavour.stocks_price_history sph
                    where
                        sph.ticker_symbol = ?
                    and 
                        sph.trading_date between ? and ?
                """;
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        preparedStatement.setString(1,ticker);
        preparedStatement.setDate(2, Date.valueOf(fromDate));
        preparedStatement.setDate(3,Date.valueOf(toDate));
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<StockPriceHistoryDTO> specificSPH = new ArrayList<>();
        while (resultSet.next()){
            StockPriceHistoryDTO stockPriceHistoryDTO = new StockPriceHistoryDTO(resultSet.getString("ticker_symbol"),
                                                                                resultSet.getDate("trading_date").toLocalDate(),
                                                                                resultSet.getBigDecimal("open_price"),
                                                                                resultSet.getBigDecimal("close_price"),
                                                                                resultSet.getBigDecimal("high_price"),
                                                                                resultSet.getBigDecimal("low_price"),
                                                                                resultSet.getBigDecimal("volume"));
            specificSPH.add(stockPriceHistoryDTO);
        }
        return specificSPH;
    }
}
