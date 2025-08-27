package asgnm4Employee;
import java.math.BigDecimal;
public class EmpPlayGround {
    public static void main(String[] args) {
        //developer1
        Developer dev1 = new Developer("Karthik",new BigDecimal(1000));
        //tester1
        Tester test1= new Tester("Sahith",new BigDecimal(1000));
        //manager1
        Manager manager1 =  new Manager("Murali", new BigDecimal(1000));
        manager1.AddsubOrd(dev1);
        manager1.AddsubOrd(test1);
//        System.out.println(dev1.toString());
//        System.out.println("The yearly bonus Dev1 gets :"+dev1.bonusCal());
//        System.out.println(test1.toString());
//        System.out.println("The yearly bonus test1 gets :"+test1.bonusCal());
//        System.out.println(manager1.toString());
//        System.out.println("The yearly bonus manager1 gets :"+manager1.bonusCal());
        System.out.println(manager1.getSubOrdinatesMan());
        System.out.println(manager1);
    }
}
