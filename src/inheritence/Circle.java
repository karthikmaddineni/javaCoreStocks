package inheritence;

import java.math.BigDecimal;

public class Circle implements Shape{
    private BigDecimal radius;
    @Override
    public BigDecimal calculateArea() {
        return radius.multiply(radius).multiply(new BigDecimal(Math.PI));
    }

    @Override
    public BigDecimal calculatePerimeter() {
        return radius.multiply(new BigDecimal(2).multiply(new BigDecimal(Math.PI)));
    }

    public BigDecimal getRadius() {
        return radius;
    }

    public void setRadius(BigDecimal radius) {
        this.radius = radius;
    }
}
