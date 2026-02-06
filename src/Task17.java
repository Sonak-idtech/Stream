import java.util.List;

public class Task17 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,4,6,8,2);

        numbers.stream().filter(n -> n > 5).forEach(System.out::println);
    }

}
