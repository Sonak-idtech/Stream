import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task24 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(4,1,7,2);

        List <Integer> result  =
                numbers.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(result);
    }

}
