package inheritence;

import java.math.BigDecimal;

public class ShapesPlayGround {
    public static void main(String[] args) {
        Circle circle1 = new Circle();
        circle1.setRadius(new BigDecimal(50));
        System.out.println("The area of Circle is :"+circle1.calculateArea());
        System.out.println("The perimeter of Circle is:"+circle1.calculatePerimeter());
        circle1.geometry();//this is an default method which doesn't need to implement from interface

        Square square1 = new Square(new BigDecimal(10),new BigDecimal(10));
        System.out.println("the area of square is :"+square1.calculateArea());
        System.out.println("the perimeter of square is :"+square1.calculatePerimeter());

        Rectangle rectangle1 =new Rectangle(new BigDecimal(10),new BigDecimal(20));
        System.out.println("the area of rectangle is :"+rectangle1.calculateArea());
        System.out.println("the perimeter of rectangle is :"+rectangle1.calculatePerimeter());
    }
}
