package FEBPROJECT.src.dinesh.Java8.StreamAPI.IntermediateOperations;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindFirst {
    public static void main(String[] args) {
        Map <Integer,String> dataMatch = new HashMap<>();
        dataMatch.put(1,"Victor");
        dataMatch.put(2,"Santa");
        dataMatch.put(4,"john");
        dataMatch.put(5,"Ayyappa");

Map<Integer, String> DataMatch = dataMatch.entrySet()
                .stream()
        .filter(data1 -> data1.getKey()> 0)
                .filter(data -> data.getValue().startsWith("S"))
                //.findFirst()
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));

        System.out.println(DataMatch);

        Optional<Map.Entry<Integer, String>> firstEntry = dataMatch.entrySet()
                .stream()
                .findFirst();

        System.out.println(firstEntry);

        firstEntry.ifPresent(entry -> System.out.println("First entry key =" + entry.getKey()+ ",Value = " + entry.getValue()));


     }
}
