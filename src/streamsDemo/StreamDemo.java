package streamsDemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {
        // if the user wants to do functional and declarative operations on collections, we use streams
        // Stream is the sequence of elements which supports functional and declarative operations

        List<Integer> list = Arrays.asList(1,2,3,4,5);
        System.out.println(   list.stream()
                .filter(x->x%2 == 0).count());

        //Creating Streams
        //1. from collections
        List<Integer> numbers = new ArrayList<>();
        Stream<Integer> stream = numbers.stream();

        //2. from arrays
        String arr[] = {"a","b"};
        Stream<String> array = Arrays.stream(arr);

        //3. using streamOf
        Stream<Integer> streamOf = Stream.of(1, 2, 3, 4);

        //4.Infinite Streams
        Stream<Integer> generate = Stream.generate(() -> +1);
        List<Integer> collect = Stream.iterate(1, x -> x + 1).limit(50).collect(Collectors.toList());
        System.out.println(collect);

    }
}
