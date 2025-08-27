package asgnm4Employee;

import java.math.BigDecimal;

public class Tester extends Employee {
    public Tester(String name, BigDecimal salary) {
        setName(name);
        setSalary(salary);
        setJobDuty("Test Applications");
        setJobTitle("Tester");
    }

    @Override
    public BigDecimal bonusCal() {
        return getSalary().multiply(new BigDecimal(0.05));
    }
}
