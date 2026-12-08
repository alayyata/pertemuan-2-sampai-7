/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_tujuh;

/**
 *
 * @author WINDOWS 11
 */
//contoh polymorphism overrloading
public class kalkulator {
   int tambah(int a, int b){
       return a + b ;
   } 
   double tambah(double a, double b){
       return a + b;
   }
    public static void main(String[] args) {
       kalkulator k = new kalkulator();
        System.out.println(k.tambah(3, 5));
        System.out.println(k.tambah(2.5, 1.5));
    }
}

