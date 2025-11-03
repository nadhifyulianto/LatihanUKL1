package Latihan;

import java.util.Scanner;

public class LatihanUKL1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("===Selamat datang di JNT===");
        System.out.println("Masukan Berat Paket Anda");
        int berat = input.nextInt();
        System.out.println("Masukan jarak tempuh paket anda (km) ");
        int jarak = input.nextInt();

        int total;
        if (10 >= jarak) {
        total = berat*4000;  
        }else{
        total = berat*6000;
        }

        System.out.println("Masukan panjang paket anda");
        int panjang = input.nextInt();
        System.out.println("Masukan lebar paket anda");
        int lebar = input.nextInt();
        System.out.println("Masukan tinggi paket anda");
        int tinggi = input.nextInt();

        int volumePaket = panjang*lebar*tinggi;

        if (volumePaket > 100) {
        total += 50000;  
        }
        else{
        total += 0;
        }
        System.out.println("total biaya paket anda adalah "+total);

    }
}
