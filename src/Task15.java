import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Task15 {
    public static void main(String[] args) {
        classEmployee employee1 = new classEmployee("Ali",2345);
        classEmployee employee2 = new classEmployee("Bob",1234);
        classEmployee employee3 = new classEmployee("David",3456);

        List<classEmployee> employees = new ArrayList<>();
        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);
        System.out.println(employees.stream().collect(Collectors.averagingDouble(classEmployee::getSalary)));

    }

}
