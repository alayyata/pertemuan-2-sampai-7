/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_lima;

/**
 *
 * @author WINDOWS 11
 */
public class rekeningGiro extends superclassRekening {
    private double limitTarik;
    
    public rekeningGiro(String noRek, String nama, double saldo, double limitTarik){
        super(noRek, nama, saldo);
        this.limitTarik = limitTarik;
    }
    @Override
    
    
    public void tarik(double jumlah) {
        if (jumlah > limitTarik) {
            System.out.println("Gagal! Penarikan melebihi limit penarikan Giro (Limit: Rp" + limitTarik + ")");
        } else if (jumlah > getSaldo()) {
            System.out.println("Gagal! Saldo tidak mencukupi.");
        } else {
            // Jika valid, lakukan penarikan menggunakan method dari superclass
            super.tarik(jumlah);
            System.out.println("Berhasil menarik: Rp" + jumlah);
        }
    }

    // Getter untuk limitTarik
    public double getLimitTarik() {
        return limitTarik;
    }

   
}



