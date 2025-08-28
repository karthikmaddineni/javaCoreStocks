package eurekaAccounts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class MapsPlayGround {
    public static void main(String[] args) {
        //map doesn't hold duplicates key, but can have duplicate values
        Map<String,String> mapStocks = new HashMap<>();
        mapStocks.put("MSFT","Bill Babai");
        mapStocks.put("TSLA","Melon Husk");
        mapStocks.put("INFY","Murthy Garu");
        mapStocks.put("Eureka","*******");
        System.out.println("The Map has : "+mapStocks);
        System.out.println(mapStocks.get("TSLA"));
        //the below is the map entry of the HashMap
        Map.Entry<String,String> testMapEntry = Map.entry("3MCARE","Karthik");
        System.out.println(testMapEntry);
        mapStocks.put("INFY","Maddineni");
        System.out.println(mapStocks);

    }
}
