/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.perpustakaansederhana;

/**
 *
 * @author user
 */
import java.util.Scanner;

public class PerpustakaanSederhana {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] buku = {
            "Buku Pemrograman Java Dasar",
            "Buku Algoritma dan Struktur Data",
            "Buku Jaringan Komputer",
            "Buku Basis Data Fundamental",
            "Buku Rekayasa Perangkat Lunak"
        };

        int pilihan;

        do {
            System.out.println("=== Aplikasi Perpustakaan Sederhana ===");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("--- Daftar Buku ---");
                    for (int i = 0; i < buku.length; i++) {
                        System.out.println((i + 1) + ". " + buku[i]);
                    }
                    break;  

                case 2:
                    System.out.println("\n--- Pinjam Buku ---");
                    for (int i = 0; i < buku.length; i++) {
                        System.out.println((i + 1) + ". " + buku[i]);
                    }
                    System.out.print("Pilih nomor buku yang ingin dipinjam: ");
                    int pinjam = input.nextInt();

                    if (pinjam >= 1 && pinjam <= buku.length) {
                        System.out.println("Buku \"" + buku[pinjam - 1] + "\" berhasil dipinjam!");
                    } else {
                        System.out.println("Nomor buku tidak valid!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Kembalikan Buku ---");
                    System.out.println("Buku berhasil dikembalikan!");
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan aplikasi perpustakaan!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);

        input.close();
    }
}
