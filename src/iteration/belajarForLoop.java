package iteration;

public class belajarForLoop {
    public static void main(String[] args) {
        int nilai = 5;
        /* For, code ; for (initialization; testExpression; update),
        digunakan untuk menjalankan sebuah blok kode untuk beberapa kali.
        Terdiri dari : initialization; testExpression; update
         */
//        for (int i = 1; i <= nilai; ++i) {
//            System.out.println("Test For Loop " + i);
//        }

        // For Break
//        for (int i = 1; i <= nilai; ++i) {
//            if (i == 3) break; // perintah berhenti jika nilai sudah = 3
//            System.out.println("Test For Loop " + i);
//        }
        // For Continue
        for (int i = 1; i <= nilai; ++i) {
            if (i == 3) continue; // perintah jika nilai == 3 diskip
            System.out.println("Test For Loop " + i);
        }

        /* For Each atau For Array
        bentuk lebih advance dari For Loop Statement,
        digunakan untuk iterasi Array.
        pada contoh dibawah ini loop dieksekusi sekali untuk setiap elemen
        di array dan tidak menggunakan counter, karena jumlah iterasinya sudah ditentukan
        dari ukuran Array-nya
         */
        int [] numbers = {2,3,4,5,6,7}; // create an array

        for (int number : numbers) { // iterating through the Array
            System.out.println(number);
        }
        // contoh lain
        String [] mobil = {"Toyota", "Suzuki", "Mazda","Honda"};

        for (String cars : mobil) {
            System.out.println(cars);
        }

    }
}
