package streamsProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamsDemo {

    public static void main(String[] args) {

        List<Integer> integerList= Arrays
                .asList(1,4,2,3,6,24,56,27,-3,-45,67,89,45,34,50);

        //1.	Filter Even Numbers:
        System.out.println("Number List "+integerList);
        List<Integer> evenNumber=integerList.stream()
                .filter(n->n%2==0)
                .toList();
        System.out.println("Even number List "+evenNumber);
        //2.	Find Maximum:
        int first = integerList.stream().max(Integer::compare).get();
        System.out.println("Find Maximum "+first);

        //3.	Find Min:
        first = integerList.stream().min(Integer::compare).get();
        System.out.println("Find Minimum "+first);

        //4. Sum of elements
        int sum=integerList.stream().reduce(Integer::sum).get();
        System.out.println("Sum of elements "+sum);

    }
}
