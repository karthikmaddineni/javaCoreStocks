package eurekaAccounts.stocks.dao;

import eurekaAccounts.stocks.exception.StockException;
import eurekaAccounts.stocks.vo.SectorVO;
import eurekaAccounts.stocks.vo.SubSectorVO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LookupDAO extends BaseDAO {
    public LookupDAO() throws SQLException {
    }

    //getting all the sector details.............................
    public ArrayList<SectorVO> getAllSectorDetails() {
        String sqlQurey = """
                select
                    *
                    from
                        endeavour.sector_lookup
                """;
        ArrayList<SectorVO> allSectors = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                SectorVO sectorVO = new SectorVO(resultSet.getInt("sector_id"), resultSet.getString("sector_name"));
                allSectors.add(sectorVO);
            }
        }catch (SQLException e) {
            throw new StockException("An exception occurred when getting all sector details", e.getCause());
        }catch (NullPointerException e){
            throw new StockException("An exception occurred when getting all sector details", e.getCause());
            //System.out.println("Failed to execute qurey to get the lookupDAO :"+e);
            //e.printStackTrace();
        }
        return  allSectors;
    }
    //getting all the subsector details....................................
    public ArrayList<SubSectorVO> getAllSubSectorDetails() throws SQLException {
        String sqlQurey = """
                select
                    *
                    from
                        endeavour.subsector_lookup
                """;
        ArrayList<SubSectorVO> allSubSectors = new ArrayList<>();
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            SubSectorVO subSectorVO = new SubSectorVO(resultSet.getInt("subsector_id"), resultSet.getInt("sector_id"),resultSet.getString("subsector_name"));
            allSubSectors.add(subSectorVO);
        }
        return allSubSectors;
    }
    //getting specific ticker symbol, with user input...................................
    public ArrayList<String> getSpecificTickerSymbol(String ticker_symbol) throws SQLException {
        String sqlQurey= """
                select
                    sl.ticker_symbol
                    from
                        endeavour.stocks_lookup sl
                    where
                        sl.ticker_symbol = ?
                """;
        ArrayList<String> ticker_symbols =  new ArrayList<>();
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        preparedStatement.setString(1,ticker_symbol);
        ResultSet resultSet=preparedStatement.executeQuery();
        System.out.println(resultSet);
        while (resultSet.next()){
            String ticker_s = resultSet.getString("ticker_name");
            ticker_symbols.add(ticker_s);
        }
        return ticker_symbols;
    }
}
