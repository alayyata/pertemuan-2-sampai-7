/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_lima;

/**
 *
 * @author WINDOWS 11
 */
public class superclassRekening {
    protected String noRek;
    protected String nama;
    protected double saldo;
    
    public superclassRekening (String noRek, String nama, double saldo){
        this.noRek = noRek;
        this.nama = nama;
        this.saldo = saldo;
    }
    
    public void setor (double jumlah){
        saldo += jumlah;
    }
    public void tarik(double jumlah){
        if (jumlah <= saldo){
            saldo -= jumlah;
        }else{
            System.out.println("saldo tidak cukup!");
        }
    }
        public double getSaldo(){
            return saldo;
        }
}

