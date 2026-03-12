package pkg123240103_kuis;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class Pengirim {
    private static int counter =1 ;
    
    private String idPengirim ;
    private String Nama ;
    
    public Pengirim (String Nama){
        this.idPengirim = String.format("c%03d", counter++);
        this.Nama = Nama ;
    }
    
    public String getNama() {
        return  Nama ;
    }
    
    public String getIdPengirim() {
        return  idPengirim ;
    }
    
}
