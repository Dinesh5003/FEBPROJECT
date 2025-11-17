package FEBPROJECT.src.dinesh.Java8.StreamAPI.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

public class CollectionsStream {
    public static void main(String[] args) {
        List<String> Bowlers = Arrays.asList("Axar", "Kuldeep", "Shami", "bhuvanesh");

        //Convert list toi stream
        Stream<String> StreamBowlers = Bowlers.stream();

        StreamBowlers.forEach(System.out::println);


        Map<Integer, String> Ranks = new TreeMap<>();

        Ranks.put(3, "Vicky");
        Ranks.put(4, "Sambu");
        Ranks.put(1, "Bala");
        Ranks.put(2, "Lakshmi");
        Ranks.put(5,"vani");

        //Stream<Map<Integer, String>> RankHolders
        Stream <Integer> RankHolders = Ranks.keySet().stream();



        for (Map.Entry<Integer, String> Courses : Ranks.entrySet()){
            System.out.println("Rank NO: "+Courses.getKey() + " and Rank Holder Name is: " + Courses.getValue());
        }
    }


}
