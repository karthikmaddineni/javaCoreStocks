package asgnm4Employee;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Manager extends Employee{

    ArrayList<Employee> subOrdinatesMan = new ArrayList<>();
    public Manager(String name, BigDecimal salary) {
        setName(name);
        setSalary(salary);

        setJobDuty("Manage people");
        setJobTitle("Manager");
    }

    public ArrayList<Employee> getSubOrdinatesMan() {
        return subOrdinatesMan;
    }

    public void setSubOrdinatesMan(ArrayList<Employee> subOrdinatesMan) {
        this.subOrdinatesMan = subOrdinatesMan;
    }

    public void AddsubOrd(Employee empObj){
        subOrdinatesMan.add(empObj);
    }


    @Override
    public String toString() {
        return "Manager = " +getName()+
                "Salary = " +getSalary()+
                ", subOrdinatesMan=" + subOrdinatesMan +
                '}';
    }

    @Override
    public BigDecimal bonusCal() {
        return getSalary().multiply(new BigDecimal(0.20));
    }
}
