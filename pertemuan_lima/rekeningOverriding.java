/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_lima;

/**
 *
 * @author WINDOWS 11
 */
public class rekeningOverriding {
    protected double saldo;
    public void tarik (double jumlah){
        saldo -= jumlah;
        System.out.println("tarik : Rp"+jumlah);   
    }
}
class Alayya extends rekeningOverriding{
    
    @Override
    public void tarik(double jumlah){
        double biayaAdmin = 2_500;
        saldo -= (jumlah + biayaAdmin);
        System.out.println("tarik : Rp" + jumlah+ "biaya admin : Rp"+ biayaAdmin  );
    }
}
