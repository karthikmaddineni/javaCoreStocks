package asgnm3Dobjects;

import java.math.BigDecimal;

public class Cube implements ThreeDShapes{
    private BigDecimal side;

    public Cube(BigDecimal side) {
        this.side = side;
    }

    @Override
    public BigDecimal calculateVolume() {
        return side.multiply(side).multiply(side);
    }

    @Override
    public BigDecimal calculateSurfaceArea() {
        return side.multiply(new BigDecimal(6));
    }

    @Override
    public BigDecimal calculatePerimeter() {
        return null;
    }
}
