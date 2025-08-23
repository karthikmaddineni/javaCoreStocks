package asgnm3Dobjects;

import java.math.BigDecimal;

public class Cylinder implements ThreeDShapes{
    private BigDecimal radius;
    private BigDecimal height;

    public Cylinder(BigDecimal radius, BigDecimal height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public BigDecimal calculateVolume() {
        return radius.multiply(radius).multiply(height).multiply(new BigDecimal(Math.PI));
    }

    @Override
    public BigDecimal calculateSurfaceArea() {
        return radius.multiply(new BigDecimal(Math.PI)).multiply(new BigDecimal(2)).multiply(height.add(radius));
    }

    @Override
    public BigDecimal calculatePerimeter() {
        return null;
    }
}
