/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_lima;

/**
 *
 * @author WINDOWS 11
 */
public class rekeningConstructor {
    protected String noRek;
    protected String nama;
    protected double saldo;
    
    public rekeningConstructor(String noRek, String nama, double saldo){
        this.noRek = noRek;
        this.nama = nama;
        this.saldo = saldo;
    }
}

 class rekeningTabungan extends rekeningConstructor{
    private double bunga;
    
    public rekeningTabungan(String noRek, String nama, double saldo, double bunga){
        super(noRek, nama, saldo);
        this.bunga = bunga;
    }
}
        

    
    
