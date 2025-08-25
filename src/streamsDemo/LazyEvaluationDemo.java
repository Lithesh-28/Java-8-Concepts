package streamsDemo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LazyEvaluationDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Anna", "Chiru", "bob", "man");

        Stream<String> stream = names.stream().filter(x -> {
            System.out.println("Filtering: " + x);
            return x.length() > 3;
        });

        System.out.println("Before terminal operation");

        List<String> list = stream.toList();

        System.out.println("After terminal operation: "+list);
    }
}
