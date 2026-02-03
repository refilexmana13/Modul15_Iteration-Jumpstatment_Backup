package iteration;
/* dalam While Statement, test expression akan dievaluasi dan loop statement hanya
akan dieksekusi jika expression bernilai TRUE dan berhenti jika FALSE, Test expression dapat berupa tipe
Boolean
 */
public class belajarWhile {
    public static void main(String[] args) {
    // WHILE LOOP
    // declare variable
        int i = 1, n = 3;
    // While Loop from 1 to 3
        while (i <= 3) {
            System.out.println("Test While Loop "+ i);
            i++;
        }

    /* Do While Loop
    Loop Statement akan selalu dieksekusi minimal sekali dan akan lanjut untuk dieksekusi
    selama expression bernilai TRUE
     */
    // do.... WHile loop 1 sampai 5
//    do {
//        System.out.println("Do While " + i);
//        i++;
//    } while (i < n);

    // While dengan Break
        int nilai = 0;

//        while (nilai < 10) {
//            System.out.println(nilai);
//            if (nilai == 7) break; // perintah untuk berhenti jika nilai sudah sampai 7
//            nilai++;
//        }
     // While dengan Continue
//        while (nilai < 10){
//            nilai++;
//            if (nilai == 7)continue; // perintah untuk skip no 7 dan melanjutkan sampai 10
//            System.out.println(nilai);
//        }

    // Implementasi Automation
        boolean isElementDisplayed = true;
        int maxTry = 3;

        while (isElementDisplayed && (maxTry>0)){
        System.out.println("click element");
        maxTry--;
        }

    }
}
