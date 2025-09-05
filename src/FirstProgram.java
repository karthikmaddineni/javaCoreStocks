import eurekaAccounts.stocks.vo.Stock;

public class FirstProgram {
    public static void main(String[] args) {
        int a = 56;//Declaring a variable and intializing it
        int b;//Declaring
        b = 44;//intiating
        System.out.println("Hello Karthik");
        addition(a, b);
        float c = 12.22f;
        float d = 12.34f;
        float_Addition(c, d);
        byte e1 = 127;
        long e = 20;
        short f = 11111;
        double g = 30.00;
        boolean h = true;
        int first = 10;
        int second = 20;
//        System.out.println(checkValue(first, second));
//        System.out.println("multi value is " + multi(20, 30, 40));
//        System.out.println("div value is " + div(20, 100));
//        System.out.println("sub value is " + sub(20, 100));
//creating an object
        Stock firstStock = new Stock();
        //and setting the values to it
        firstStock.setTickerSymbol("AAPL");
        firstStock.setMarketCap(400000000);
        firstStock.setCurrentRatio(34.00);
        firstStock.setSectorId(37);
        firstStock.setSubsectorId(260);
//      System.out.println("First eurekaAccounts.stocks.vo.Stock ticker is " + firstStock.getTickerSymbol());
//      System.out.println("First eurekaAccounts.stocks.vo.Stock Object is " + firstStock);
        //here creating objects and setting the values at same time
        Stock sampleStock = new Stock("3MCARE",456789,65.8,35,376);
        //pass by reference
        //basically in java, evrything is passByvalue, everytime when we call some method with params, we always pass the
        //copy of the value, not the referenc of the original, even for non-primitive, we always send the copy of the reference, so the objects referenec can be changed
        editMyStock(sampleStock);
        int one =20;
        int two =30;
        editMyInts(one,two);
        System.out.println(one);
        Stock secondStock = createStockObject();
        //write another method which takes all required inputs to create stock object
//        eurekaAccounts.stocks.vo.Stock teslaStock = createNewStockObject("TSLA", 400000, 4.5, 34, 340);
//        eurekaAccounts.stocks.vo.Stock metaStock = createNewStockObject("META", 450000, 4.0, 35, 330);
//        eurekaAccounts.stocks.vo.Stock nvdaStock = createNewStockObject("NVDA", 4503030, 4.9, 27, 344);
    }

    private static void editMyInts(int one, int two) {
        one = 21;
        two = 31;
    }

    //pass by reference
    private static void editMyStock(Stock sampleStock) {
        sampleStock.setTickerSymbol("CNGT");
    }

    private static Stock createNewStockObject(String ts,long mc,double cr,int si,int ssi) {
        return new Stock(ts,mc,cr,si,ssi);

    }
    private static Stock createStockObject() {
        Stock secondStock = new Stock("MSFT",4000000,5.26,45,340);
        System.out.println("Second stock object is "+secondStock);
        return  secondStock;
    }
    public static int addition(int first,int second){
        int third = first + second;
        System.out.println("Addition of " + first +" and " + second +" is " + third);
        return third;
    }
    public static float float_Addition(float first, float second){
        float third= first + second;
        System.out.println("Addition of " + first +" and " + second +" is " + third);
        return third;
    }
    public static boolean checkValue(int first,int second){
       return first > second;
    }
    public static float multi(float first,float second,float third){
        return first*second*third;
    }
    public static float div(float first, float second){
        return first/second;
    }
    public static float sub(float first, float second){
        return first - second;
    }
}
