import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Task35 {
    public static void main(String[] args) {

        List<String> names = List.of("A","B","A");

       Set<String> result =  names.stream().collect(Collectors.toSet());
       System.out.println(result);
    }

}
