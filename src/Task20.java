import java.util.List;

public class Task20 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,3,5,6);

        System.out.println(numbers.stream().anyMatch(x -> x % 2 == 0));
    }

}
