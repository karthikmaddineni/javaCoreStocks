package eurekaAccounts.stocks.dao;

import eurekaAccounts.stocks.vo.CompanyLocation;

import java.sql.*;
import java.util.ArrayList;

public class Codetest extends BaseDAO{
    public Codetest() throws SQLException {
    }

    public ArrayList<CompanyLocation> getCompanyLocations() throws SQLException {
        ArrayList<CompanyLocation> companyLocations = new ArrayList<>();
        String sqlQurey = """
                select
                    *
                    from 
                        endeavour.company_locations
                """;

        PreparedStatement preparedStatement = connection.prepareStatement(sqlQurey);
        ResultSet resultSet = preparedStatement.executeQuery();
        while(resultSet.next()){
            CompanyLocation companyLocation=new CompanyLocation(
                    resultSet.getString("ticker_symbol"),
                    resultSet.getString("address"),
                    resultSet.getString("city"),
                    resultSet.getString("zip"),
                    resultSet.getString("country"),
                    resultSet.getString("state")
            );
            companyLocations.add(companyLocation);
        }
        System.out.println(companyLocations);
        return companyLocations;
    }
}

