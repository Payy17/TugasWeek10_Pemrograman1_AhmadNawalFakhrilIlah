package Week10;

import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] angka = new int [10];
            for (int i = 0; i < angka.length; i++){
                System.out.println("Anngka ke " + (i + 1) + " = ");
                angka [i] = in.nextInt();
            }

            for (int i = 0; i < angka.length; i++) {
                System.out.println("Angka Anga Data : " + angka[i]);
            }

            for (int i : angka) {
                System.out.print(i + " ");
            }

    }
    
}
