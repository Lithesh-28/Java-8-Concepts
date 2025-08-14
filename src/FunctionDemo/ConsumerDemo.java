package FunctionDemo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<List<Integer>> listConsumer1 = li -> {
          for(Integer i : li){
              System.out.println(i+100);
          }
        };
        Consumer<List<Integer>> listConsumer2 = li ->{
          for(Integer i : li){
              System.out.println(i);
          }
        };

        Consumer<List<Integer>> consumer = listConsumer2.andThen(listConsumer1);
        consumer.accept(Arrays.asList(1,2,3,4,5));

    }
}
