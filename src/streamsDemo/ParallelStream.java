package streamsDemo;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class ParallelStream {

    public static void main(String[] args) {
        // A type of Stream that enables parallel processing on elements
        //Allowing multiple threads to parts of streams simultaneously
        //improving performance on large data sets
        //used when working with large datasets and independent tasks
        long stratTime = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();
        List<Long> factorialsList = list.stream().map(ParallelStream::factorial).toList();
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken by streams are: "+(endTime-stratTime));

        stratTime = System.currentTimeMillis();
        List<Long> factorialsList2 = list.parallelStream().map(ParallelStream::factorial).toList();
        endTime = System.currentTimeMillis();
        System.out.println("Time taken by streams are: "+(endTime-stratTime));

        // cumulative sum
        List<Integer> num = Arrays.asList(1,2,3,4,5);
        // int sum = 0; needs atomicInteger for threads because effectively final variables are needed
        AtomicInteger sum = new AtomicInteger(0);
        List<Integer> cumulativeSum = num.parallelStream().map(sum::addAndGet).toList();
        System.out.println("Expected output is [1,3,5,10,15]");
        System.out.println("Actual output is "+cumulativeSum); // due to dependent tasks parallelStream gives inconsistent output


    }

    private static long factorial(int n){
        long result = 1;
        for(int i=1;i<n;i++){
            result*=i;
        }
        return result;
    }
}
