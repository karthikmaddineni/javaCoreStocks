import eurekaAccounts.stocks.vo.SectorVO;
import eurekaAccounts.stocks.vo.Stock;
import eurekaAccounts.stocks.vo.SubSectorVO;
import java.sql.*;
import java.util.ArrayList;

//java database connection
public class JdbcExample {
    private static String jdbcUrl = "jdbc:postgresql://endeavourtech.ddns.net:50271/StocksDB";
    private static  String userName = "evr_sql_app";
    private static String password = "5LViU5pLkSjRHECec9NF4wRxxV";
    //we use the drivers to connect an database
    public static void main(String[] args) throws SQLException {
        //here we are creating the instanec of the database
        Connection connection = DriverManager.getConnection(jdbcUrl,userName,password);
        //query the database and get_sector_lookup data
        //getAllSectors(connection);
//        getAllSubSectors(connection);
        ArrayList<String> tickersList = new ArrayList<>();
        tickersList.add("MSFT");
        tickersList.add("TSLA");
        tickersList.add("NVDA");
        //getSpecificSF(tickersList,connection);
        getSpecificSubSector(258,connection);
    }

    private static void getSpecificSubSector(int subsectorID,Connection connection) throws SQLException {
        String sqlQurey= """
                select
                    *
                    from
                        endeavour.subsector_lookup sl
                    where
                        sl.subsector_id = ?
                """;
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        preparedStatement.setInt(1,subsectorID);
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<SubSectorVO> allSubSectors = new ArrayList<>();
        while (resultSet.next()){
            SubSectorVO subSectorVO = new SubSectorVO();
            subSectorVO.setSubSectorId(resultSet.getInt("sector_id"));
            subSectorVO.setSubSectorId(resultSet.getInt("subsector_id"));
            subSectorVO.setSubSectorName(resultSet.getString("subsector_name"));
            allSubSectors.add(subSectorVO);
            //System.out.println(subSectorVO.toString());
        }
        System.out.println(allSubSectors.get(0));
    }

    private static void getSpecificSF(ArrayList<String> tickersList,Connection connection) throws SQLException {
        String sqlQurey= """
                select
                    *
                    from
                        endeavour.stock_fundamentals sf
                    where
                        sf.ticker_symbol in (
                """;
//to get the multiple ?
//      String repeat ="?".repeat(tickersList.size());
        String remainderQurey = new String();
        for(String ticker:tickersList){
            remainderQurey = remainderQurey+"'"+ticker+"'"+",";
        }
        remainderQurey = remainderQurey.substring(0,remainderQurey.length()-1) + ")";
        //here we are appending the qurey
        sqlQurey = sqlQurey + remainderQurey;
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        //here we are replacing the qurey,.. if we use the (?,?,?) in sqlqurey
        //        preparedStatement.setString(1,tickersList.get(0));
//        preparedStatement.setString(2,tickersList.get(1));
//        preparedStatement.setString(3,tickersList.get(2));
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<Stock> stockF = new ArrayList<>();
        while (resultSet.next()){
            Stock stock = new Stock();
            stock.setTickerSymbol(resultSet.getString("ticker_symbol"));
            stock.setSubsectorId(resultSet.getInt("subsector_id"));
            stock.setSectorId(resultSet.getInt("sector_id"));
            stock.setCurrentRatio(resultSet.getInt("current_ratio"));
            stock.setMarketCap(resultSet.getLong("market_cap"));
            stockF.add(stock);
            //System.out.println(stockF.toString());
        }
        System.out.println(stockF.toString());

    }

    //below isto get all the subsectors
    private static void getAllSubSectors(Connection connection) throws SQLException{
        String sqlQurey= """
                select
                    *
                    from
                        endeavour.subsector_lookup
                """;
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<SubSectorVO> allSubSectors = new ArrayList<>();
        while (resultSet.next()){
            SubSectorVO subSectorVO = new SubSectorVO();
            subSectorVO.setSubSectorId(resultSet.getInt("sector_id"));
            subSectorVO.setSubSectorId(resultSet.getInt("subsector_id"));
            subSectorVO.setSubSectorName(resultSet.getString("subsector_name"));
            allSubSectors.add(subSectorVO);
            System.out.println(subSectorVO.toString());
        }
        System.out.println(allSubSectors.toString());
    }
    //below is the method to getAllthesectors
    private static void getAllSectors(Connection connection) throws SQLException {
        String sqlQurey = """
                select
                    *
                    from
                        endeavour.sector_lookup
                """;
        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        ResultSet resultSet = preparedStatement.executeQuery();
        ArrayList<SectorVO> allSectors = new ArrayList<>();
        while (resultSet.next()){
            SectorVO sectorVO = new SectorVO();
            sectorVO.setSectorId(resultSet.getInt("sector_id"));
            sectorVO.setSectorName(resultSet.getString("sector_name"));
            allSectors.add(sectorVO);
            System.out.println(sectorVO.toString());
        }
        System.out.println(allSectors.toString());
    }
}
