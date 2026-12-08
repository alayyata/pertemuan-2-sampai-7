/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_lima;

/**
 *
 * @author WINDOWS 11
 */
public class rekeningTabungan extends superclassRekening{
    private double bunga;
    
    public rekeningTabungan(String noRek, String nama, double saldo, double bunga){
        super(noRek, nama, saldo);
        this.bunga = bunga;
    }
    public double getSaldo(){
        return saldo;
    }
    public double hitungBunga(){
        return getSaldo() * (bunga / 100);
    }
    public void setBunga(double bunga){
         this.bunga = bunga;
    }
    public double getBunga(){
         return bunga;
    }

}