/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_Tiga;

/**
 *
 * @author WINDOWS 11
 */
import java.util.Scanner;

public class sistemATM {
    public static void main(String[] args) {
        nasabah n1 = new nasabah();
        n1.nama = "ahmad";
        n1.alamat = "Jakarta"; 
        n1.NIK = "123456";

        rekening rekening1 = new rekening();
        rekening1.nomorRekening = "001";
        rekening1.namaPemilik = n1.nama; 
        rekening1.namaBank = "mandara";
        rekening1.saldo = 1000000;
        
                

        ATM atm1 = new ATM();
        atm1.saldo = rekening1.saldo; 


        Scanner input = new Scanner(System.in);
        int pilihan;
        boolean berjalan = true;

        System.out.println("=== SELAMAT DATANG DI ATM " + rekening1.namaBank.toUpperCase() + " ===");
        
        while (berjalan) {
            System.out.println("\nMenu ATM:");
            System.out.println("1. Cek Informasi Rekening & Saldo");
            System.out.println("2. Tarik Tunai");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu (1-3): ");
            
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- INFORMASI REKENING ---");
                    rekening1.nomorRekening();
                    rekening1.namaBank();
                    rekening1.namaPemilik();
                    atm1.CekSaldo();
                    break;
                    
                case 2:
                    System.out.print("\nMasukkan nominal penarikan: Rp ");
                    int jumlahTarik = input.nextInt();
                    
                 
                    if (jumlahTarik > atm1.saldo) {
                        System.out.println("Transaksi Gagal! Saldo Anda tidak mencukupi.");
                    } else if (jumlahTarik <= 0) {
                        System.out.println("Nominal tidak valid!");
                    } else {
                        atm1.TarikTunai(jumlahTarik);
                        
                        // Sinkronisasi balik ke saldo rekening agar data tetap update
                        rekening1.saldo = atm1.saldo; 
                        System.out.println("Penarikan berhasil.");
                    }
                    break;
                    
                case 3:
                    System.out.println("\nTerima kasih telah menggunakan layanan ATM kami.");
                    berjalan = false;
                    break;
                    
                default:
                    System.out.println("\nPilihan tidak valid! Silakan pilih menu 1-3.");
            }
            System.out.println("================================");
        }
        
        input.close();
    }
}
