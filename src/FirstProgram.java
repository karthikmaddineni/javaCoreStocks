public class FirstProgram {
    public static void main(String[] args) {
        int a = 56;//Declaring a variable and intializing it
        int b;//Declaring
        b = 44;//intiating
        System.out.println("Hello Karthik");
        addition(a,b);
        float c = 12.22f;
        float d = 12.34f;
        float_Addition(c,d);
        byte e1 = 127;
        long e = 20;
        short f = 11111;
        double g = 30.00;
        boolean h = true;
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
}
