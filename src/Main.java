import java.awt.*;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
filterevenNos();
        CountnosA();
        removeDupli();
        Employee E1 = new Employee(2345);
        Employee E2 = new Employee(23445);
        Employee E3 = new Employee(3453254);

        List<Employee> employees = Arrays.asList(E1,E2,E3);
        List<Employee>sorted = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());
        System.out.println(sorted);

    }
    public static void filterevenNos(){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,8);
        List<Integer> evenNumbers=numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);
    }

    public static void CountnosA(){
        List<String>words=Arrays.asList("Apple","Ball","Ant","Bat");
        long count = words.stream()
                .filter(w->w.startsWith("A"))
                .count();
        System.out.println(count);
    }
    public static void removeDupli(){
        List<Integer>list=Arrays.asList(1,2,2,3,3,3,3,4);
        List<Integer>unique=list.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(unique);
    }





}