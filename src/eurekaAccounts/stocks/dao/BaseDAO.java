package eurekaAccounts.stocks.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BaseDAO implements AutoCloseable {
    private static String jdbcUrl = "jdbc:postgresql://endeavourtech.ddns.net:50271/StocksDB";
    private static  String userName = "evr_sql_app";
    private static String password = "5LViU5pLkSjRHECec9NF4wRxxV";
    protected static Connection connection;

    public BaseDAO() throws SQLException {
        System.out.println("Trying to get the DB connection::");
        try {
            connection = DriverManager.getConnection(jdbcUrl, userName, password);
            //this.connection = connection;
        }catch (SQLException e){
            e.printStackTrace();
            System.out.println("An Exception occurred when trying to connect DB:: "+e);
        }
        }

    @Override
    public void close() throws Exception {
        connection.close();
    }
}
