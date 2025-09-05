package eurekaAccounts;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class CollectionsPlayGround {
    public static void main(String[] args) {
        //below is the creating an arraylist with String type
        ArrayList<String> tickerList = new ArrayList<>(
                Arrays.asList("NVDA","GOOG")
        );
        tickerList.add("MSFT");
        tickerList.add("TSLA");
        tickerList.add("NVDA");
        tickerList.add("COSTCO");
        System.out.println(tickerList);
        System.out.println("ArrayList Size is :"+tickerList.size());
        tickerList.remove(1);
        System.out.println(tickerList);
        System.out.println("ArrayList Size is :"+tickerList.size());
        boolean costc0 = tickerList.remove("COSTCO");
        boolean _3MCARE = tickerList.remove("3MCARE");
        System.out.println(tickerList);
        System.out.println("ArrayList Size is :"+tickerList.size());
        System.out.println("Does it removed costco :"+costc0);
        System.out.println("Does it removed 3MCARE :"+_3MCARE);

        ArrayList<String> sample1 = new ArrayList<>();
        System.out.println("Is sample1 empty :"+sample1.isEmpty());
        sample1.add("IYLLY");
        sample1.add("INFY");
        tickerList.addAll(sample1);
//        System.out.println("The addition of Sample1 to tickerList :"+tickerList);
        for(int i=0;i<tickerList.size();i++){
            System.out.println("The current ticker is :"+tickerList.get(i));
        }
        for(String ticker:tickerList){
            System.out.println("\n The current ticker is :"+ticker);
        }
        Collections.sort(tickerList);
        System.out.println("Sorted ArrayList using sort() :"+tickerList);
        //junk list holds diff kinds of data_types,..here <> is not needed
        ArrayList junkArrayList = new ArrayList<>();
        junkArrayList.add("MSFT");
        junkArrayList.add(new BigDecimal(23.34));
        junkArrayList.add(new CheckingsAccount("123456",new BigDecimal(123.123)));
        System.out.println(junkArrayList);

    }
}
