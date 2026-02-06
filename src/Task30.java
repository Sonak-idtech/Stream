import java.util.List;
import java.util.stream.Collectors;

public class Task30 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3);

        List<String> result = numbers.stream().map(String::valueOf).toList();
        System.out.println(result);

    }

}
