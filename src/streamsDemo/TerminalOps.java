package streamsDemo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class TerminalOps {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        //1.collect
        list.stream().skip(2).collect(Collectors.toList());
        list.stream().skip(2).toList();

        //2. forEach
        list.stream().skip(2).forEach(x-> System.out.println(x));

        //3. reduce:- combines elements to produce single result
        Optional<Integer> optionalInteger = list.stream().reduce(Integer::sum);
        System.out.println(optionalInteger.get());

        //4. count

        //5. anyMatch , allMatch , noneMatch
        boolean b = list.stream().anyMatch(x -> x % 2 == 0);
        System.out.println(b);

        boolean b1 = list.stream().allMatch(x -> x > 0);
        System.out.println(b1);

        boolean b2 = list.stream().noneMatch(x -> x < 0);
        System.out.println(b2);

        //6. findFirst, findAny
        System.out.println(list.stream().findFirst().get());
        System.out.println(list.stream().findAny().get());

        //7. toArray
        Object[] array = Stream.of(1, 2, 3, 4).toArray();

        //8. min/max
        Optional<Integer> max = Stream.of(22, 44, 3, 1, 5)
                .max(Comparator.naturalOrder());
        System.out.println("max"+max);

        Optional<Integer> min = Stream.of(44, 77, 88, 66, 5, 1)
                .min(Comparator.naturalOrder());
        System.out.println("min"+min);

        //9. forEachOrder
        // Same as forEach but here order is maintained

        //Example: filtering and collecting Names
        List<String> names = Arrays.asList("Anna","Bob","mom","Chiru");
        List<String> list1 = names.stream()
                .filter(x -> x.length() > 3)
                .toList();
        System.out.println(list1);

        //Example: Squaring and sorting numbers
        List<Integer> num = Arrays.asList(1,4,3,2,6,5);
        List<Integer>sorted  = num.stream()
                .map(x -> x * x)
                .sorted().toList();
        System.out.println(sorted);

        //Example summing numbers
        System.out.println(num.stream().reduce(Integer::sum).get());

        //Example Counting occurrence of character
        String s = "Hello world";
        System.out.println(s.chars().filter(x->x=='l').count());

        // once the terminal operation is used! stream cannot be used again 


    }
}
