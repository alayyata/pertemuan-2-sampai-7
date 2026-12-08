/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_empat;

/**
 *
 * @author WINDOWS 11
 */
public class ATMEncapsulation {
    String namaBank;
    String alamatBank;
    private double saldo;

    public ATMEncapsulation(String namaBank, String alamatBank, double saldo) {
        this.namaBank = namaBank;
        this.alamatBank = alamatBank;
        this.saldo = saldo;
    }
    public String getNamaBank(){
        return namaBank;
    }
    
    public String getAlamatBank(){
        return alamatBank;
    }

    public double getSaldo() {
        return saldo;
    }
    
      public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            System.out.println("Saldo awal tidak boleh minus!");
        } else {
            this.saldo = saldo;
        }
    }

    public void CekSaldo() {
        System.out.println("Saldo Anda saat ini: Rp " + this.saldo);
    }
    
    public void SetorTunai(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah setoran harus lebih dari Rp 0!");
        } else {
            this.saldo += jumlah; // Saldo bertambah
            System.out.println("Setor tunai berhasil sebesar: Rp " + jumlah);
        }
    }

    public void TarikTunai(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah penarikan harus lebih dari Rp 0!");
        } else if (jumlah > this.saldo) {
            System.out.println("Transaksi Gagal! Saldo Anda Tidak Cukup.");
        } else {
            this.saldo -= jumlah; // Saldo berkurang
            System.out.println("Tarik tunai berhasil sebesar: Rp " + jumlah);
        }
    }
}


