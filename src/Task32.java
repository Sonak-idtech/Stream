import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Task32 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,4,-5);

        System.out.println((Integer) numbers.stream().mapToInt(Integer::intValue).sum());
    }

}
