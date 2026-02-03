package iteration;

public class prModul15 {
    public static void main(String[] args) {
//        String [] warna = {"hitam", "biru", "putih", "merah", "kuning"};
//
//        System.out.println("warnanya adalah = ");
//
//        for (String warnanya : warna) {
//            System.out.println(warnanya);
//        }

        String [] warna = {"hitam", "biru", "putih", "merah", "kuning"};
        System.out.println("=====warna putih tidak disebut=====");
        for (String warnanya : warna){
            if (warnanya.equals("putih")) continue;
            System.out.println(warnanya);
        }

    }
}
