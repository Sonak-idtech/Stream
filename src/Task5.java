import java.util.List;

public class Task5 {

    public static void main(String[] args) {
        List<String> names = List.of("Bob","Alice","Andrew","Charlie");

       names.stream().filter(n -> n.startsWith("A")).findFirst().ifPresent(System.out::println);
    }

}
