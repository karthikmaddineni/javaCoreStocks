package inheritence;

import java.math.BigDecimal;

public interface Shape {

    BigDecimal calculateArea();
    BigDecimal calculatePerimeter();

    default void geometry(){
        System.out.println("Geometry");
    }
}
