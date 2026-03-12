/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240103_kuis;

/**
 *
 * @author Lab Informatika
 */
public class KirimSameDay extends PaketKiriman{
    public  KirimSameDay(double ongkirDasar ) throws DataKirimTidakValidException {
        
       super(ongkirDasar);
       this.namaPaket = "Kirim SameDay" ;
        
    }
    
    @Override
    public double hitungTotalHarga (){
        return ongkirDasar + 10000 ;
    }
}