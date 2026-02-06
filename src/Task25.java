import java.util.List;

public class Task25 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(9,3,6,0,-3);

        numbers.stream().min(Integer::compareTo).ifPresent(System.out::println);
    }

}
