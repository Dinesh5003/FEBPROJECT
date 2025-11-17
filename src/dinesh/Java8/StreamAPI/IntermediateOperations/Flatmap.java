package FEBPROJECT.src.dinesh.Java8.StreamAPI.IntermediateOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Flatmap {
    public static void main(String[] args) {

        List<List<String>> Neetgroups = Arrays.asList(
                Arrays.asList("John", "Martin", "Sham"),
                Arrays.asList("Justin", "Martin", "vikarnth") // List allows Duplicates.
        );

        System.out.println("Before Concatting the string of two groups using Flatmap method :"+"\n"+Neetgroups);
        List<String> FlatMappingTheGroups = Neetgroups.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println("\n"+"After Concatting the string of two groups using Flatmap method :"+"\n"+ FlatMappingTheGroups);

//        @Override
//        public String toString () {
//            return "Flatmap{" +
//                    "Neetgroups=" + Neetgroups +
//                    ", FlatMappingTheGroups=" + FlatMappingTheGroups +
//                    '}';
//
//        }

    /*public static void main(String[] args) {
        Flatmap FlatMapping = new Flatmap();
        System.out.println("After Concatting the string of two groups using Flatmap method :"+"\n"+FlatMapping);
    }*/
    }
}




