import eurekaAccounts.stocks.vo.Stock;

import java.math.BigDecimal;

public class ObjectInheritancePlayground {
    public static void main(String[] args) {
        Stock teslaStock1 = new Stock("TSLA",3454345,3.454,45,341);
        Stock teslaStock2 = new Stock("TSLA",3454345,3.454,45,341);

        int a = 56;
        int b = 56;
        boolean testEquality = a==b;
        System.out.println("Is a equals to b : "+testEquality);

        String sampl1 = "karthik";
        String sampl2 = "karthik";
        boolean testEquality2 = sampl1==sampl2;
        System.out.println("Is sampl1 equals to sampl2 :"+testEquality2);

        BigDecimal c = new BigDecimal(23);
        BigDecimal d = new BigDecimal(23);
        boolean testEquality3 = c.equals(d);
        System.out.println("Is c equals to d :"+testEquality3);
        //unless we override it in line bigDecimal class, java will compare the hex-codes of the two classes
        System.out.println("Are tesl1 and tesl2 equals :"+teslaStock1.equals(teslaStock2));

    }
}
