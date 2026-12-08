/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_Tiga;

/**
 *
 * @author WINDOWS 11
 */
public class ATM {
double saldo;

   void CekSaldo(){
            System.out.println("saldo : Rp" + saldo);
        }
        void SetorTunai(double jumlah)
        {
            saldo = saldo + jumlah;
            System.out.println("Setor: Rp." + jumlah);
        }
        void TarikTunai(double jumlah)
        {
            if (jumlah <= saldo){
            saldo = saldo - jumlah;
                System.out.println("tarik");
            }else{
                System.out.println("Saldo Anda Tidak Cukup!");
            }
        }
}
               
     
    
