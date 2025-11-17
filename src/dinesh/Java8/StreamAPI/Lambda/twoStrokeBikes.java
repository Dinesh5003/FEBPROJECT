package FEBPROJECT.src.dinesh.Java8.StreamAPI.Lambda;

public interface twoStrokeBikes {
    void bikes();

    public static void main(String[] args) {
        twoStrokeBikes twoStroke = new twoStrokeBikes() {
            @Override
            public void bikes() {
                System.out.println("this is a Anonomous class");
            }
        };
    }
}
