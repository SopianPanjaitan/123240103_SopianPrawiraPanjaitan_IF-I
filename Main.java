

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240103_kuis;
/**
 *
 * @author Lab Informatika
 */
import java.awt.BorderLayout;
import java.util.Scanner;
import pkg123240103_kuis.DataKirimTidakValidException;
import pkg123240103_kuis.Pengirim;

public class main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;

        String rekap = "";
        do {
            System.out.println("\n==  SISTEM PENGIRIMAN PAKET - JasaKirimKita ====");
            System.out.println("1.Tambah Pengiriman");
            System.out.println("2.Keluar");
            System.out.println("Pilih menu : ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                try {
                    System.out.println("\n---Data Pengirim---");

                    System.out.println("Nama : ");
                    String Nama = input.nextLine();

                    Pengirim Pengirim = new Pengirim (Nama);
                    System.out.println("\n---Data Paket---");
                    System.out.println("Harga paket/barang : ");
                    double hargaPaket = input.nextDouble();
                    if (hargaPaket <= 0) {
                        System.out.println("[ERROR] Harga paket harus lebih dari 0!");
                        continue;
                    }
                    System.out.println("Ongkir paket/barang : ");
                    double ongkirongkirDasar = input.nextDouble();
                    
                    System.out.println("Jenis Pengiriman (1. Regular / 2. Ekspres / 3. SameDay): ");
                    int jenis = input.nextInt();

                        
                    paketKiriman kirim ;
                    
                    if (jenis == 1)
                    {
                        kirim = new kirimReguler (ongkirDasar)
                    }
                    else if (jenis == 2)
                    {
                        kirim = new kirimEkspres (ongkirDasar)
                    }
                    else if (jenis == 3)
                    {
                        kirim = new kirimSameDay (ongkirDasar)
                    }
                    else{
                        System.out.println("HArap masukkan angka pad menu saja");
                    }
                }
                
                int dikon ;
                
                if (hargaPaket >=30000) {
                    diskon = 40000 ;
                }
                
                rekap +="pengirim : " + Pengirim.getNama() + "\n" ;
                rekap +="Paket : " + namaPaket.getNama() + "\n" ;
                rekap +="Total Ongkir : Rp " + Paket.hitungTotalHarga() + "\n" ;
                rekap +="diskon : " + Pengirim.getNama() + "\n" ;
                rekap +="---------------------------------\n" ;
                
                System.out.println("OK paket berhasil dipesan");
            } catch (DataKirimTidakValidException e){
                    System.out.println("[EROR]"+ e.getmassage());
                    }catch (Expection e) {
                            System.out.println("[EROR} input data ga valid");
                            }input.nextLine();
            }
            while (menu != 2);
         System.out.println("Rekap Pesanan");
         if(rekap.equals("")){
              System.out.println("Belum ada pesanan");
         }else{
              System.out.println(rekap);
         }
         System.out.println("======================");        
        }
    }
