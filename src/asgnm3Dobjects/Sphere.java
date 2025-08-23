package asgnm3Dobjects;

import java.math.BigDecimal;

public class Sphere implements ThreeDShapes{
    private BigDecimal radius;

    public Sphere(BigDecimal radius) {
        this.radius = radius;
    }

    @Override
    public BigDecimal calculateVolume() {
        return radius.multiply(radius).multiply(radius).multiply(new BigDecimal(Math.PI)).multiply(new BigDecimal(4/3));
    }

    @Override
    public BigDecimal calculateSurfaceArea() {
        return radius. multiply(radius).multiply(new BigDecimal(Math.PI)).multiply(new BigDecimal(4));
    }

    @Override
    public BigDecimal calculatePerimeter() {
        return null;

    }

    @Override
    public String toString() {
        return "Sphere{" +
                "radius=" + radius +
                '}';
    }
}
