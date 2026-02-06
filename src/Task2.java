import java.util.List;

public class Task2 {

    public static void main(String[] args) {
        List<String> names = List.of("java","stream","api");
        names.stream().map(String::toUpperCase).forEach(System.out::println);
    }

}
