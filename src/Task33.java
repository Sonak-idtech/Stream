import java.util.List;
import java.util.stream.Collectors;

public class Task33 {
    public static void main(String[] args) {

        List<String> items = List.of("pen","pencil","eraser");

        System.out.println(items.stream().count());
    }

}
