/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_lima;

/**
 *
 * @author WINDOWS 11
 */
public class mainInheritance {
    public static void main(String[] args) {
        System.out.println("=== Sistem Rekening Bank ===");
        
        // Parameter: nomorRekening, namaPemilik, saldoAwal, bunga(%)
        rekeningTabungan tabunganBudi = new rekeningTabungan("001", "Budi", 1300000.00, 2.5);
        
        System.out.println("Rekening Tabungan");
        System.out.println("No. Rekening : " + tabunganBudi.noRek);
        System.out.println("Nama Pemilik : " + tabunganBudi.nama);
        System.out.printf("Saldo        : Rp%,.2f\n", tabunganBudi.getSaldo());
        System.out.printf("Bunga (2,5%%) : Rp%,.2f\n", tabunganBudi.hitungBunga());
        
        System.out.println("-----------------------------------");
        
        // Parameter: nomorRekening, namaPemilik, saldoAwal, limitTarik
        rekeningGiro giroSari = new rekeningGiro("002", "Sari", 2000000.00, 500000.00);
        
        System.out.println("Rekening Giro");
        System.out.println("No. Rekening : " + giroSari.noRek);
        System.out.println("Nama Pemilik : " + giroSari.nama);
        System.out.printf("Saldo        : Rp%,.2f\n", giroSari.getSaldo());
        System.out.printf("Limit Tarik  : Rp%,.2f\n", giroSari.getLimitTarik());
        
        System.out.println("-----------------------------------");
        
        
    }
}


