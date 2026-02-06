import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task8 {
    public static void main(String[] args) {
        List<String> words = List.of("apple","banana","kiwi");
        Map<String, Integer> collect = words.stream().collect(Collectors.toMap(w -> w,
                w -> w.length()));
        System.out.println(collect);

    }

}
