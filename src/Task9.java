import java.util.List;

public class Task9 {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(10,50,30);

        numbers.stream().max(Integer::compareTo).ifPresent(System.out::println);
    }

}
