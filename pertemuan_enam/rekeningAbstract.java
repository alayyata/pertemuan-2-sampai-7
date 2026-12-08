/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_enam;

/**
 *
 * @author WINDOWS 11
 */
abstract class rekeningAbstract {
    protected String nama;
    protected double saldo;
    
    //constructor
   public rekeningAbstract(String nama, double saldo){
      this.nama = nama;
      this.saldo = saldo;
   }
   public String getnama(){
       return nama;
   }
   public double getSaldo(){
       return saldo;
   }
   abstract double hitungBiayaAdmin();
}
