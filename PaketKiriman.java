

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240103_kuis;
/**
 *
 * @author Lab Informatika
 */

public abstract class PaketKiriman {
    protected String namaPaket ;
    protected double ongkirDasar ;
    protected double hargaPaket ;
    
public PaketKiriman (double ongkirDasar) throws DataKirimTidakValidException{
    
    if ( ongkirDasar <=0) {
        throw new DataKirimTidakValidException ("Haraga dasar hsrus lebih dari 0");
    }
    this.ongkirDasar = ongkirDasar ;
}
    public String getNamaPaket (){
        return namaPaket ;
    }
    public abstract double hitungTotalHarga() ;
}
