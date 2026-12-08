/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_Dua;

/**
 *
 * @author WINDOWS 11
 */
import java.util. Scanner;

public class ATM_Prosedural {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int saldo = 1000000; 
        
        System.out.println("ATM");
        
        
        for (int i = 1; i <= 3; i++) {
            System.out.print("Masukkan PIN : ");
            if (input.nextInt() == 123456) break; 
            
            System.out.println("PIN Salah! Percobaan ke-" + i + " dari 3.\n------------------------------------");
            
            if (i == 3) { // Jika sudah percobaan ke-3 dan masih salah
                System.out.println("\n[PERINGATAN] Anda telah salah memasukkan PIN sebanyak 3 kali.");
                System.out.println("Kartu Anda tertelan! Silakan hubungi bank terdekat.");
                System.exit(0); 
            }
        }
        
        
        while (true) {
            System.out.println("\nmenu pilihan\n1. Cek Saldo\n2. Tarik Tunai\n3. Setor Tunai\n4. Keluar");
            System.out.print("Pilih Menu: ");
            int pilihan = input.nextInt();
            
            switch(pilihan) {
                case 1:
                    System.out.println("sisa saldo = " + saldo);
                    break;
                case 2:
                    System.out.print("Masukkan nominal Tarik Tunai: ");
                    int tarik = input.nextInt();
                    if (tarik <= saldo) {
                        saldo -= tarik; 
                        System.out.println("Tarik tunai berhasil. sisa saldo = " + saldo);
                    } else {
                        System.out.println("Maaf, saldo Anda tidak mencukupi.");
                    }
                    break;
                case 3:
                    System.out.print("Masukkan nominal Setor Tunai: ");
                    saldo += input.nextInt();
                    System.out.println("Setor tunai berhasil. sisa saldo = " + saldo);
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan ATM kami.");
                    input.close();
                    System.exit(0);
                default:
                    System.out.println("Pilihan menu tidak valid!");
            }
            System.out.println("------------------------------------");
        }
    }
}
    
            
     
       