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
public class sistemATM_MultiUser {
     public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        // 1. MEMBUAT DAFTAR BANYAK NASABAH & REKENING (3 Akun Contoh)
        // Data Nasabah 1
        nasabah n1 = new nasabah(); n1.nama = "Ahmad";
        rekening rek1 = new rekening();
        rek1.nomorRekening = "001"; rek1.namaPemilik = n1.nama; rek1.namaBank = "Mandara"; rek1.saldo = 1000000;

        // Data Nasabah 2
        nasabah n2 = new nasabah(); n2.nama = "Budi";
        rekening rek2 = new rekening();
        rek2.nomorRekening = "002"; rek2.namaPemilik = n2.nama; rek2.namaBank = "Mandara"; rek2.saldo = 2500000;

        // Data Nasabah 3
        nasabah n3 = new nasabah(); n3.nama = "Citra";
        rekening rek3 = new rekening();
        rek3.nomorRekening = "003"; rek3.namaPemilik = n3.nama; rek3.namaBank = "Mandara"; rek3.saldo = 500000;

        // Masukkan semua rekening ke dalam Array agar bisa dicari
        rekening[] daftarRekening = {rek1, rek2, rek3};
        // Daftar PIN yang berurutan sesuai nomor rekening (001 -> 111111, 002 -> 222222, dst)
        int[] daftarPIN = {111111, 222222, 333333};

        System.out.println("====================================");
        System.out.println("     ATM MULTI-USER BANK MANDARA    ");
        System.out.println("====================================");

        // 2. PROSES LOGIN (Input No Rekening & PIN)
        rekening rekeningAktif = null;
        int indeksAkun = -1;
        
        for (int percobaan = 1; percobaan <= 3; percobaan++) {
            System.out.print("Masukkan Nomor Rekening : ");
            String inputNoRek = input.next();
            System.out.print("Masukkan PIN            : ");
            int inputPIN = input.nextInt();
            
            // Logika pencarian data akun yang cocok
            for (int i = 0; i < daftarRekening.length; i++) {
                if (daftarRekening[i].nomorRekening.equals(inputNoRek) && daftarPIN[i] == inputPIN) {
                    rekeningAktif = daftarRekening[i];
                    indeksAkun = i;
                    break; // Akun ditemukan!
                }
            }
            
            if (rekeningAktif != null) {
                System.out.println("------------------------------------");
                System.out.println("Login Berhasil! Selamat Datang, " + rekeningAktif.namaPemilik);
                break; // Keluar dari loop login
            }
            
            System.out.println("Nomor Rekening atau PIN Salah!");
            System.out.println("Percobaan ke-" + percobaan + " dari 3.");
            System.out.println("------------------------------------");
            
            if (percobaan == 3) {
                System.out.println("\n[PERINGATAN] Salah akses 3 kali.");
                System.out.println("Akses diblokir! Hubungi bank terdekat.");
                System.exit(0);
            }
        }

        // 3. HUBUNGKAN REKENING YANG AKTIF KE MESIN ATM
        ATM atm = new ATM();
        atm.saldo = rekeningAktif.saldo; 

        // 4. PERULANGAN MENU TRANSAKSI (Sesuai Akun yang Login)
        while (true) {
            System.out.println("\n========= MENU PILIHAN ATM =========");
            System.out.println("1. Cek Informasi & Saldo");
            System.out.println("2. Tarik Tunai");
            System.out.println("3. Setor Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu (1-4): ");
            int pilihan = input.nextInt();
            System.out.println("====================================");
            
            switch(pilihan) {
                case 1:
                    System.out.println("      STRUK INFORMASI REKENING      ");
                    System.out.println("------------------------------------");
                    rekeningAktif.nomorRekening();
                    rekeningAktif.namaBank();
                    rekeningAktif.namaPemilik();
                    atm.CekSaldo();
                    break;
                    
                case 2:
                    System.out.print("Masukkan nominal Tarik Tunai: ");
                    double tarik = input.nextDouble();
                    atm.TarikTunai(tarik);
                    rekeningAktif.saldo = atm.saldo; // Simpan perubahan ke rekening aktif
                    break;
                    
                case 3:
                    System.out.print("Masukkan nominal Setor Tunai: ");
                    double setor = input.nextDouble();
                    atm.SetorTunai(setor);
                    rekeningAktif.saldo = atm.saldo; // Simpan perubahan ke rekening aktif
                    break;
                    
                case 4:
                    System.out.println("Terima kasih telah bertransaksi, " + rekeningAktif.namaPemilik);
                    System.out.println("Silakan ambil kartu ATM Anda.");
                    input.close();
                    System.exit(0);
                    
                default:
                    System.out.println("Pilihan menu tidak valid!");
            }
            System.out.println("====================================");
        }
    }
}