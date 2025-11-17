package FEBPROJECT.src.dinesh.Java8.StreamAPI.Lambda;

//this was a Java 8 feature to reduce code and avoid creating more classes.
public class WithLambdaExpression {
    public static void main(String[] args) {
        twoStrokeBikes Yamaaha = () -> System.out.println("This is yamaha class printed with lambda expression");
        Yamaaha.bikes();

        twoStrokeBikes bajaj =() -> System.out.println("This is bajaj class printed with lambda expression");
        bajaj.bikes();

        twoStrokeBikes yezdi =() -> System.out.println("This is yezdi class printed with lambda expression");
        yezdi.bikes();
    }
}
