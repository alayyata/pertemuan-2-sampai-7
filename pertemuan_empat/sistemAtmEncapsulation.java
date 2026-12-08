/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_empat;

/**
 *
 * @author WINDOWS 11
 */
import java.util.Scanner;

public class sistemAtmEncapsulation {
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        NasabahEncapsulation nasabah1 = new NasabahEncapsulation("350510101010", "Anita", "Jayakarta");
        nasabah1.setNama("ahmad");
        nasabah1.setNIK("3222222222");
        nasabah1.setAlamat("Jakarta");
        
        rekeningEncapsulation rekening1 = new rekeningEncapsulation(nasabah1.getnama(), 0,123456);
        rekening1.setSaldo(1000000);
        rekening1.setPin(654321);
        
        ATMEncapsulation atm = new ATMEncapsulation("Mandara", "Jakarta", rekening1.getSaldo());
        atm.setNamaBank("mandara");

        System.out.println("====================================");
        System.out.println("        ATM BANK " + atm.getNamaBank().toUpperCase() + "            ");
        System.out.println("====================================");
        
        for (int i = 1; i <= 3; i++) {
            System.out.print("Masukkan PIN : ");
            if (input.nextInt() ==rekening1.getpin()) {
                break; // Keluar dari loop jika PIN benar
            }
            
            System.out.println("PIN Salah! Percobaan ke-" + i + " dari 3.");
            System.out.println("------------------------------------");
            
            if (i == 3) { 
                System.out.println("\n[PERINGATAN] Anda telah salah PIN sebanyak 3 kali.");
                System.out.println("Kartu Anda tertelan! Silakan hubungi bank terdekat.");
                System.exit(0); 
            }
        }
        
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
                    // Mengakses data menggunakan fungsi Getter resmi sesuai aturan Enkapsulasi
                    System.out.println("Nomor NIK    : " + nasabah1.getNIK());
                    System.out.println("Nama Pemilik : " + rekening1.getnama());
                    System.out.println("Nama Bank    : " + atm.getNamaBank());
                    System.out.println("Alamat       :"+ nasabah1.getalamat());
                    // Memanggil fungsi cetak saldo resmi dari class ATM Anda
                    atm.CekSaldo();
                    break;
                    
                case 2:
                    System.out.print("Masukkan nominal Tarik Tunai: Rp ");
                    double nominalTarik = input.nextDouble();
                    
                    // Memproses transaksi penarikan di mesin ATM
                    atm.TarikTunai(nominalTarik);
                    
                    // SINKRONISASI: Mengunci perubahan saldo kembali ke objek rekening via Setter
                    rekening1.setSaldo(atm.getSaldo()); 
                    break;
                    
                case 3:
                    System.out.print("Masukkan nominal Setor Tunai: Rp ");
                    double nominalSetor = input.nextDouble();
    
                    // Memproses transaksi penyetoran di mesin ATM
                    atm.SetorTunai(nominalSetor);
                    
                    // SINKRONISASI: Mengunci perubahan saldo kembali ke objek rekening via Setter
                    rekening1.setSaldo(atm.getSaldo()); 
                    break;
                    
                case 4:
                    System.out.println("Terima kasih telah bertransaksi, " + rekening1.getnama() + ".");
                    System.out.println("Silakan ambil kartu ATM Anda.");
                    input.close();
                    System.exit(0); // Menutup dan menghentikan seluruh program
                    
                default:
                    System.out.println("Pilihan menu tidak valid! Silakan masukkan angka 1-4.");
            }
            System.out.println("====================================");
        }
    }
}
 

