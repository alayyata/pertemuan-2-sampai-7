/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_enam;

/**
 *
 * @author WINDOWS 11
 */
class rekeningTabunganAbstract extends rekeningAbstract{
  public rekeningTabunganAbstract(String nama, double saldo){
      super (nama,saldo);
  } 
  @Override
  double hitungBiayaAdmin(){
      return 5000;
  }
    public static void main(String[] args) {
        rekeningTabunganAbstract tabungan = new rekeningTabunganAbstract("budi",100000);
        System.out.println("nama :" + tabungan.getnama());
        System.out.println("saldo : " + tabungan.getSaldo());
        System.out.println("biaya admin : Rp" + tabungan.hitungBiayaAdmin());
    }
}
