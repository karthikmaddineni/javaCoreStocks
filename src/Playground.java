import java.math.BigDecimal;

public class Playground {
    public static void main(String[] args){
        double d1 = 56.89;
        double d2 = 45.8988;
        System.out.println(d1*d2);
        float f1 = 23.23f;
        float f2 = 87.91f;
        System.out.println(f1*f2);

        BigDecimal b1 = new BigDecimal(1.909231);
        BigDecimal b2 = new BigDecimal(5.345244);
        System.out.println(b1.multiply(b2));
        System.out.println("b1 is "+b1+" b2 is "+b2);
        System.out.println(b2.compareTo(b1));
        System.out.println(b1.add(b2));
        System.out.println(b1.divide(b2,1));
    }
}
