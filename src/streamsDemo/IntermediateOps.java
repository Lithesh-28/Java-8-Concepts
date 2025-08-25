package streamsDemo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntermediateOps {
    public static void main(String[] args) {
        // intermediate operations, converts one stream to another stream
        //They are lazy, meaning they do not execute until a terminal operation is invoked

        //1. filter
        List<String> names = Arrays.asList("Pavan", "Lithin, Chiru","Lithesh","Chiru");
        long res  = names.stream().filter(x -> x.startsWith("L")).count();
        System.out.println(res);

        //2.map
        Stream<String> stringStream = names.stream().map(String::toUpperCase);

        //3. sorted
        Stream<String> sorted = names.stream().sorted();
        Stream<String> sortedUsingComparator = names.stream()
                .sorted((a,b)->a.length()-b.length());

        //4. distinct
        System.out.println(names.stream()
                .filter(x->x.startsWith("C"))
                .distinct()
                .count());

        //5. limit
        System.out.println(Stream
                .iterate(1,x->x+1)
                .limit(100)
                .count());

        //6. skip
        System.out.println(Stream
                .iterate(1,x->x+1)
                .skip(10)
                .limit(100).count());

        //7. peek
        //performs an action on each element as it is consumed
        Stream.iterate(1,x->x+1)
                .skip(10)
                .limit(100)
                .peek(System.out::println).count();

        //8. flatMap
        //handle stream of collections, list or arrays where each element itself is a collection
        //Flattens nested structure(e.g. list of lists) so that they can be processed as a single sequence of elements
        //transform and flattens elements at the same time
        List<List<String>> listOfList = Arrays.asList(
                Arrays.asList("Apple", "banana"),
                Arrays.asList("Mango", "kiwi"),
                Arrays.asList("pear", "grape")
        );
        System.out.println(listOfList.get(1).get(1));
        System.out.println(listOfList.stream()
                .flatMap(x->x.stream())
                .map(String::toUpperCase)
                .toList());

        List<String> strings = Arrays.asList("Hello world",
                "java streams are powerful",
                "flatmap are useful");

        List<String> list = strings.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .map(String::toUpperCase).toList();
        System.out.println(list);

    }
}
