import java.util.List;

public class Task18 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3);
        numbers.stream().map(n -> n * 2).forEach(System.out::println);
    }

}
