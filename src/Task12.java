import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Task12 {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,2,4,3,5);

        List<Integer> result =
                numbers.stream().filter(n -> numbers.indexOf(n) != numbers.lastIndexOf(n)).distinct()
                .collect(Collectors.toList());
        System.out.println(result);
    }

}
