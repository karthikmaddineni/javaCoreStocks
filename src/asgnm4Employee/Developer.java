package asgnm4Employee;

import java.math.BigDecimal;

public class Developer extends Employee{
    public Developer(String name, BigDecimal salary) {
        setName(name);
        setSalary(salary);
        setJobDuty("Build applications");
        setJobTitle("Developer");
    }


    @Override
    public BigDecimal bonusCal() {
        return getSalary().multiply(new BigDecimal(0.10));
    }
}
