import java.util.List;

public class Task21 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3, -1);

        System.out.println(numbers.stream().allMatch(number -> number > 0));
    }

}
