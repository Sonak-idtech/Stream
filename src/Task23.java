import java.util.List;

public class Task23 {
    public static void main(String[] args) {
        List<String> names = List.of("Banana","Apple","Mango");

        names.stream().sorted().forEach(System.out::println);
    }

}
