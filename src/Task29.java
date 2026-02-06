import java.util.List;

public class Task29 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,2,3,3,4);

        numbers.stream().distinct().forEach(System.out::println);
    }

}
