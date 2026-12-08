/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pertemuan_enam;

/**
 *
 * @author WINDOWS 11
 */
public interface transaksiBank {
    void setor(double jumlah);
    void tarik(double jumlah);
    
    class rekeningTabungan implements transaksiBank{
        protected double saldo;
        
        @Override
        public void setor(double jumlah){
            saldo += jumlah;
        }
        @Override
        public void tarik(double jumlah){
                saldo -= jumlah;
       }
    }
   public static void main(String[] args) {
   rekeningTabungan bank = new rekeningTabungan();
   
   bank.setor(1000000);
       System.out.println("saldo setelah setor : Rp" +bank.saldo);
   
   bank.tarik(500000);
       System.out.println("saldo setelah tarik : Rp" +bank.saldo);
   }  
}
