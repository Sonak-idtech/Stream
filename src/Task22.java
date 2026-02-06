import java.util.List;

public class Task22 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3);

        System.out.println(numbers.stream().noneMatch(number -> number < 0));
    }

}
