package FunctionDemo;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierDemo {

    public static void main(String[] args) {

        Predicate<Integer> predicate = x -> x % 2 == 0;
        Function<Integer,Integer> fun = x -> x * x;
        Consumer<Integer> con = x ->  System.out.println(x);
        Supplier<Integer> supplier = () -> 100;

        if(predicate.test(supplier.get())){

            con.accept(fun.apply(supplier.get()));

        }
    }
}
