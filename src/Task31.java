import java.util.List;
import java.util.stream.Collectors;

public class Task31 {
    public static void main(String[] args) {

        List<String> words = List.of("A","B","C");

        System.out.println(words.stream().collect(Collectors.joining(",")));
    }

}
