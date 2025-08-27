package asgnm4Employee;

import java.math.BigDecimal;

public abstract class Employee {
    private String name;
    private BigDecimal salary;
    private String jobTitle;
    private String jobDuty;

    public Employee() {
    }

    @Override
    public String toString() {
        return "Employee==>>" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", jobTitle='" + jobTitle + '\'' +
                ", jobDuty='" + jobDuty + '\'' +
                '}';
    }

    public abstract BigDecimal bonusCal();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobDuty() {
        return jobDuty;
    }

    public void setJobDuty(String jobDuty) {
        this.jobDuty = jobDuty;
    }
}
