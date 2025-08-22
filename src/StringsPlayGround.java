import java.util.Arrays;
import java.util.Locale;

public class StringsPlayGround {
    public static void main(String[] args){
        String fname = "Karthik";
        String lname = "Maddineni";
        String fullName = fname +" "+ lname;
        String name = "   ";
        String name1 = "";
        String tickerSymbols = "APPL,TSLA,ABC,3MCARE";
        String[] singleTickers = tickerSymbols.split(",");
        System.out.println(singleTickers[1]);
        System.out.println(Arrays.toString(singleTickers));
        System.out.println(fullName);
        System.out.println(fname.concat(" ").concat(lname));
        System.out.println(fname.equalsIgnoreCase(fname));
        System.out.println(fname.equals(fname));
        System.out.println(fname.toUpperCase());
        System.out.println(fname.length());
        System.out.println(name.isEmpty());
        System.out.println(name.isBlank());
        System.out.println(name1.isEmpty());
        System.out.println(name1.isBlank());
        System.out.println(fname.indexOf("k"));
        System.out.println(fname.charAt(6));
    }
}
