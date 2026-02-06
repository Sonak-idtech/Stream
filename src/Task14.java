import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Task14 {

    public static void main(String[] args) {

        classEmployee employee1 = new classEmployee("Ali",2345);
        classEmployee employee2 = new classEmployee("Bob",1234);
        classEmployee employee3 = new classEmployee("David",3456);

        List<classEmployee> employees = new ArrayList<>();
        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);

        employees.stream().sorted(Comparator.comparing(classEmployee::getSalary)).forEach(System.out::println);

    }

}