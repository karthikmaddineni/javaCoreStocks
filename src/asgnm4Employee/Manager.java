package asgnm4Employee;

import java.math.BigDecimal;

public class Manager extends Employee{
    private String subOrdinate;
    public Manager(String name, BigDecimal salary,String subOrdinate) {
        setName(name);
        setSalary(salary);
        setSubOrdinate(subOrdinate);
        setJobDuty("Manage people");
        setJobTitle("Manager");
    }

    public String getSubOrdinate() {
        return subOrdinate;
    }

    public void setSubOrdinate(String subOrdinate) {
        this.subOrdinate = subOrdinate;
    }

    @Override
    public String toString() {
        return "Employee==>>" +
                "name='" + getName() + '\'' +
                ", subOrdinate='" + subOrdinate + '\'' +
                ", salary=" + getSalary() +
                ", jobTitle='" + getJobTitle() + '\'' +
                ", jobDuty='" + getJobDuty() + '\'' +
                '}';
    }

    @Override
    public BigDecimal bonusCal() {
        return getSalary().multiply(new BigDecimal(0.20));
    }
}
