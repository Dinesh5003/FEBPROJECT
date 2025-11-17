package FEBPROJECT.src.dinesh.Java8.StreamAPI.Lambda;

public class anonymousClass {
    public static void main(String[] args) {
        twoStrokeBikes twostooke = new twoStrokeBikes() {
            @Override
            public void bikes() {
                System.out.println("This is a anonymous class");
            }
        };
        twostooke.bikes();

        twoStrokeBikes Stokeyamaha = new YamahaRX100();
        Stokeyamaha.bikes();

        twoStrokeBikes StokeBajaj = new BajajChetak();
        StokeBajaj.bikes();

        twoStrokeBikes Stokeyezdi = new Yezdi350();
        Stokeyezdi.bikes();
    }
}
