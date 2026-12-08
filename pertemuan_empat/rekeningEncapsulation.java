package pertemuan_empat;

/**
 *
 * @author WINDOWS 11
 */
public class rekeningEncapsulation {
    private String namaPemilik;
    private double saldo;
    private int pin;
    
    
    public rekeningEncapsulation(String nama, double saldo, int pin){
      
    this.namaPemilik = namaPemilik;
    this.saldo = saldo;
    this.pin = pin;
    }    
    
    public String getnama(){
        return namaPemilik;
    }
    
    public double getSaldo(){
        return saldo;
    }  
    
     public int  getpin(){
        return pin;
    }  
    
    public void setnama(String nama){
         if(nama == null || nama.trim().isEmpty()){
            System.out.println("nama tidak boleh kosong!");
         } else {
             this.namaPemilik = nama;
         }
    }
    
    public void setSaldo(double saldo){ 
        if(saldo < 0){
            System.out.println("saldo tidak boleh negatif!");
        } else {
            this.saldo = saldo; 
        }
    }
    
     public void setPin(int pin) {
        this.pin = pin;
    }
     {
        setnama(namaPemilik);   
        setSaldo(saldo); 
        setPin(pin);
     }
}
