package FEBPROJECT.src.dinesh.Java8.StreamAPI.IntermediateOperations;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class UsingFilter {

    public static void main(String[] args) {
        Set<String> SchoolNames = new TreeSet<>(Set.of("VidhyaAshramam", "VidyaNiketan", "KendraVidyalaya", "ShakthiPublic", "Triveni"));

        Set<String> CBSESchools =  SchoolNames.stream()
                .filter(school -> school.startsWith("K"))
                .collect(Collectors.toSet());
        System.out.println(CBSESchools);

        List<Integer> SchoolID = new ArrayList<>(List.of(45,35,67,78,89));

        Set<Integer> ID = SchoolID.stream()
                //.map(Int -> Int.compareTo(89))
                .filter(id -> id.equals(89))
                .collect(Collectors.toSet());
        System.out.println(ID);
    }




}
