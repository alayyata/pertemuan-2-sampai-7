/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan_tujuh;

/**
 *
 * @author WINDOWS 11
 */
// contoh polymorphism overriding
public class hewan {
    void suara(){
        }
    }
    class kucing extends hewan{
        @Override
        void suara(){System.out.println("meong!");
        }
    }
    class anjing extends hewan{
        @Override
        void suara(){System.out.println("guk!");
        }
    }
    class sapi extends hewan{
        @Override
        void suara(){System.out.println("moo!");    
    }
 }
 class main{
     public static void main(String[] args) {
         hewan h1 = new kucing();
         hewan h2 = new anjing();
         
        h1.suara();
        h2.suara();
     }
 }
