package FEBPROJECT.src.dinesh.Java8.StreamAPI.Stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class ArrayStream {
    public static void main(String[] args) {
        Integer[] YearsOfManufacture = {1978, 1983, 1989, 1995, 1999, 2008, 2009};

        //Convert Array to Stream
        Stream <Integer> ProductionYear = Arrays.stream(YearsOfManufacture);

        ProductionYear.forEach(System.out::println);


        System.out.println("\n"+"\n"+"Academic programs in institution: ");

        String [] Programs = {"Master's of Engineering","Master's of science", "Master's of Arts and science", "Phd.Doctorate"};

        //Convert Array to Stream
        Stream<String> AcademicPrograms = Arrays.stream(Programs);
        AcademicPrograms.forEach(System.out::println);


        /*Stream <Integer> Produce = Arrays.stream(YearsOfManufacture);
        System.out.println(Produce);
        Produce.forEach(System.out::println);*/

    }


}
