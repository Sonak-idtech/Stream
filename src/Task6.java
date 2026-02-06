import java.util.List;

public class Task6 {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(3,1,4,2);

        List<Integer> result =
                numbers.stream()
                        .map(n -> n * n)
                        .sorted()
                        .toList();

        System.out.println(result);
    }

}
