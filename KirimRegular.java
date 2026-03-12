
package pkg123240103_kuis;

public class KirimRegular extends PaketKiriman implements  DiskonOngkir {
    public  KirimRegular(double ongkirDasar ) throws DataKirimTidakValidException {
        
       super(ongkirDasar);
       this.namaPaket = "Kirim Reguler" ;
        
    }
    
    @Override
    public double hitungTotalHarga (){
        return ongkirDasar - diskon ;
    }
}
