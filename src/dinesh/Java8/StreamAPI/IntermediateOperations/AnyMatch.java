package FEBPROJECT.src.dinesh.Java8.StreamAPI.IntermediateOperations;

import java.util.Set;
import java.util.TreeSet;

public class AnyMatch {
    public static void main(String[] args) {
        Set<String> BikeBrands = new TreeSet<>(Set.of("Hero MotoCorp","Honda", "Royal Enfield", "Bajaj", "TVS", "Yamaha", "and KTM"));

        boolean Brands = BikeBrands.stream()
                .map(bran -> bran.toUpperCase() ).sorted()
                .anyMatch(name -> name.contains("HONDA"));

        System.out.println(Brands);
    }
}
