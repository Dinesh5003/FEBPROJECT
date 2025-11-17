package FEBPROJECT.src.dinesh.Java8.StreamAPI.IntermediateOperations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UsingMap {
    public static void main(String[] args) {
        Map<Integer, List<String>> RankOfGasAgencies = Stream.of(
                Map.entry(1, List.of("Hp", "bharatgas")),
                Map.entry(3, List.of("Nayara", "Indane")),
                Map.entry(4, List.of("Shivgas", "Gogas")),
                Map.entry(5, List.of("reliance")),
                Map.entry(6, List.of("Essar"))
        ).collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1,  // Merge function (not needed here, but required for toMap)
                TreeMap::new      // Creates a TreeMap instead of HashMap
        ));

        // Printing the map
        RankOfGasAgencies.forEach((rank, agencies) ->
                System.out.println("Rank " + rank + ": " + agencies)
        );
        
        //Map <Integer, List<String>> SchoolDetails = new TreeMap<>(Map.of(1205,Arrays.asList("vidhyaByapodh")));
        List<String> Top_learners = Arrays.asList("vikram", "Bharath", "Manoj", "Ayush", "surya");

        List<String> Learners = Top_learners.stream().
                map(String::toLowerCase).map(String::toUpperCase).//filter(learn -> learn.startsWith("O") )
                collect(Collectors.toList());

        System.out.println(Learners);
    }
}
