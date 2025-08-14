package FunctionDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FunctionChaining {
    public static void main(String[] args) {
        Function<Integer,Integer> function1 = s -> 2 * s;
        Function<Integer,Integer> function2 = s -> s * s * s;

        System.out.println(function1.andThen(function2).apply(3));
        System.out.println(function2.andThen(function1).apply(3));

        List<Integer> ls = new ArrayList<>();
        ls.add(20);
        ls.add(30);
        ls.add(30);
        ls.add(30);
        ls.add(30);

        Function<List<Integer>,List<Integer>> identityFunction = Function.identity();
        System.out.println(identityFunction.apply(ls));

    }
}
