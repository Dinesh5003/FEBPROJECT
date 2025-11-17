package FEBPROJECT.src.dinesh.Java8.StreamAPI.IntermediateOperations;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Sorted {
    public static void main(String[] args) {
        List<List<Integer>> EvenNumbers = new ArrayList<>();
        List<Integer> EvenNumberGroup1 = new ArrayList<>(Set.of(2,4,6,10,16,24));
        List<Integer> EvenNumberGroup2 = new ArrayList<>();
        EvenNumberGroup2.add(12);
        EvenNumberGroup2.add(22);
        EvenNumberGroup2.add(32);
        EvenNumberGroup2.add(42);
        EvenNumberGroup2.add(52);

        EvenNumbers.add(EvenNumberGroup1);
        EvenNumbers.add(EvenNumberGroup2);

        System.out.println(EvenNumbers);

        System.out.println("Even Numbers in the list is:" +EvenNumbers);

        List<Integer> SortAllEvenNumbers = EvenNumbers.stream()
                .flatMap(eve-> eve.stream())
                .filter(e -> e % 2 == 0)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("After Sorting the two Stes of integer:" +SortAllEvenNumbers);
    }
}
