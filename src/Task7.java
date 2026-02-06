import java.util.List;

public class Task7 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,4,5,6);
       //Sum of All Even Numbers
        System.out.println(numbers.stream()
                .filter(n -> n % 2 == 1)
                .mapToInt(Integer::intValue)
                .sum());
    }

}
