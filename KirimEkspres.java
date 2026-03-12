package pkg123240103_kuis;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class KirimEkspres extends PaketKiriman{
    public  KirimEkspres(double ongkirDasar ) throws DataKirimTidakValidException {
        
       super(ongkirDasar);
       this.namaPaket = "Kirim Ekspres" ;
        
    }
    
    @Override
    public double hitungTotalHarga (){
        return ongkirDasar + 5000 ;
    }
}
