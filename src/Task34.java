import java.util.List;

public class Task34 {
    public static void main(String[] args) {

        List<String> list = List.of();
        System.out.println(list.stream().findAny().isEmpty());
    }

}
