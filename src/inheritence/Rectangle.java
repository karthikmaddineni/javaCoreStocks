package inheritence;

import java.math.BigDecimal;

public class Rectangle implements Shape {
    private BigDecimal length;
    private BigDecimal breadth;

    public Rectangle(BigDecimal length, BigDecimal breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public BigDecimal calculateArea() {
        return length.multiply(breadth);
    }

    @Override
    public BigDecimal calculatePerimeter() {
        return length.multiply(breadth).multiply(new BigDecimal(2));
    }

    public BigDecimal getLength() {
        return length;
    }

    public void setLength(BigDecimal length) {
        this.length = length;
    }

    public BigDecimal getBreadth() {
        return breadth;
    }

    public void setBreadth(BigDecimal breadth) {
        this.breadth = breadth;
    }
}
