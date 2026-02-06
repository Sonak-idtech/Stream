import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Task4 {

    public static void main(String[] args) {

        List<String> data = Arrays.asList("A",null,"B",null,"C");

        data.stream().filter(s -> s!=null).forEach(System.out::println);
        //data.stream().filter(Objects::nonNull).forEach(System.out::println);

    }

}
