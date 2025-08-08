import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {
   private int Salary;

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }

    public Employee(int salary) {
        Salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Salary=" + Salary +
                '}';
    }
}


