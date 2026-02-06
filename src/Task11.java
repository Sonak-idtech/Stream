import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task11 {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,4,5);

        Map<Boolean, List<Integer>> result = numbers.stream().
                collect(Collectors.partitioningBy(number -> number % 2 == 0));
        System.out.println(result);
    }

}
