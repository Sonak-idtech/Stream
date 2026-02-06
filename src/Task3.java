import java.util.List;

public class Task3 {

    public static void main(String[] args) {

        List<Integer> nums = List.of(5,10,15,20);
        System.out.println(nums.stream().filter(n -> n > 10).count());
    }

}
