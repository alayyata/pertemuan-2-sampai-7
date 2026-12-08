/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_empat;

/**
 *
 * @author WINDOWS 11
 */
public class NasabahEncapsulation {
   
    private String NIK;
    private String nama;
    private String alamat;
    
    public NasabahEncapsulation (String NIK, String nama, String alamat){
       
        setNIK(NIK);
        setNama(nama);
        setAlamat(alamat);
        
    }    
    public String getNIK(){
        return NIK;
    }
     public String getnama(){
        return nama;
    }
     public String getalamat(){
        return alamat;
    }
    public void setNIK (String NIK){
         if(NIK == null || NIK.trim().isEmpty()){
            System.out.println("nama tidak boleh kosong!");
     }else{
             this.NIK = NIK;
             }
     }
    public void setNama(String nama) {
        // Perbaikan: Membuat method setNama yang kurang
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
        } else {
            this.nama = nama;
        }
    }
    public void setAlamat(String alamat) {
        // Perbaikan: Membuat method setNama yang kurang
        if (alamat == null || alamat .trim().isEmpty()) {
            System.out.println("alamat tidak boleh kosong!");
        } else {
            this.alamat = alamat;
        }
    }
}
