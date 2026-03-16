package com.mycompany.persegipanjang;
public class Main {

    public static void main(String[] args) {

        // =============================================
        // Objek 1: persegiPanjang1 — menggunakan konstruktor default
        // panjang = 1, lebar = 1
        // =============================================
        PersegiPanjang persegiPanjang1 = new PersegiPanjang();
        System.out.println("===== Persegi Panjang 1 =====");
        System.out.println("Panjang  : " + persegiPanjang1.panjang);
        System.out.println("Lebar    : " + persegiPanjang1.lebar);
        System.out.println("Luas     : " + persegiPanjang1.getLuas());
        System.out.println("Keliling : " + persegiPanjang1.getKeliling());

        // =============================================
        // Objek 2: persegiPanjang2 — menggunakan konstruktor spesifik
        // panjang = 30, lebar = 40
        // =============================================
        PersegiPanjang persegiPanjang2 = new PersegiPanjang(30, 40);
        System.out.println("\n===== Persegi Panjang 2 =====");
        System.out.println("Panjang  : " + persegiPanjang2.panjang);
        System.out.println("Lebar    : " + persegiPanjang2.lebar);
        System.out.println("Luas     : " + persegiPanjang2.getLuas());
        System.out.println("Keliling : " + persegiPanjang2.getKeliling());

        // =============================================
        // Objek 3: persegiPanjang3 — menggunakan konstruktor default
        // lalu diubah nilainya menggunakan setPanjang & setLebar
        // panjang = 25, lebar = 35
        // =============================================
        PersegiPanjang persegiPanjang3 = new PersegiPanjang();
        persegiPanjang3.setPanjang(25);
        persegiPanjang3.setLebar(35);
        System.out.println("\n===== Persegi Panjang 3 =====");
        System.out.println("Panjang  : " + persegiPanjang3.panjang);
        System.out.println("Lebar    : " + persegiPanjang3.lebar);
        System.out.println("Luas     : " + persegiPanjang3.getLuas());
        System.out.println("Keliling : " + persegiPanjang3.getKeliling());
    }
}