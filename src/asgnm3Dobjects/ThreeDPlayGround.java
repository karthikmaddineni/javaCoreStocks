package asgnm3Dobjects;

import java.math.BigDecimal;

public class ThreeDPlayGround {
    public static void main(String[] args) {
        //sphere
        System.out.println("Playing with Sphere");
        Sphere sphere1 = new Sphere(new BigDecimal(1));
        System.out.println("sphere volume : "+sphere1.calculateVolume());
        System.out.println("sphere surface area : "+sphere1.calculateSurfaceArea());
        System.out.println("\t");
        //cube
        System.out.println("Playing with Cube");
        Cube cube1 = new Cube(new BigDecimal(1));
        System.out.println("cube volume : "+cube1.calculateVolume());
        System.out.println("cube surface area : "+cube1.calculateSurfaceArea());
        System.out.println("\t");
        //cylinder
        //by default object.java class will be inherited always
        System.out.println("Playing with cylinder");
        Cylinder cylinder1 = new Cylinder(new BigDecimal(2),new BigDecimal(3));
        System.out.println("cylinder volume : "+cylinder1.calculateVolume());
        System.out.println("cylinder surface area :"+cylinder1.calculateSurfaceArea());

        System.out.println("The sphere is : "+sphere1);
    }
}
