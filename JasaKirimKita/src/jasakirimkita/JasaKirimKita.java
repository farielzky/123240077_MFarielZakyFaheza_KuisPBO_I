/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jasakirimkita;

import java.util.ArrayList;
import java.util.Scanner;

public class JasaKirimKita {

    static ArrayList<Pengirim> daftarPengirim = new ArrayList<>();
    static ArrayList<PaketKiriman> daftarPaketKiriman = new ArrayList<>();
    static int jumlahPengiriman = 0;
    static Scanner sc = new Scanner(System.in);

    
    public static void main(String[] args) {
        int pil = 0;
        while(pil != 2){
            System.out.println("===  SISTEM PENGIRIMAN PAKET - JasaKirimKita ===");
            System.out.println("1. Tambah Pengiriman");
            System.out.println("2. Keluar");
            System.out.printf("Pilih menu: ");
            pil = sc.nextInt();
            sc.nextLine();
            if(pil == 1) tambahPengiriman();
        }
        tampilkanRekap();
        sc.close();
    }
    
    static void tambahPengiriman(){
        System.out.println("\n--- Data Pengirim ---");
        System.out.printf("Nama : ");
        String nama = sc.nextLine();
        
        System.out.println("\n--- Data Paket ---");
        System.out.printf("Harga paket/barang : ");
        double hargaPaket = sc.nextDouble();
        
        if(hargaPaket <= 0){
            System.out.println("[ERROR] Harga paket harus lebih dari 0\n");
            return;
        }
        
        System.out.printf("Ongkos Kirim Dasar : ");
        double ongkosDasar = sc.nextDouble();
        
        if(ongkosDasar <= 0){
            System.out.println("[ERROR] Ongkos kirim dasar harus lebih dari 0\n");
            return;
        }
        
        System.out.printf("Jenis Pengiriman (1. Regular / 2. Ekspres / 3. SameDay): ");
        int jenisPengiriman = sc.nextInt();
        
        try{
            PaketKiriman paket;
            
            switch(jenisPengiriman){
                case 1 -> paket = new KirimRegular(ongkosDasar, hargaPaket);
                case 2 -> paket = new KirimEkspres(ongkosDasar, hargaPaket);
                case 3 -> paket = new KirimSameDay(ongkosDasar, hargaPaket);
                default -> {
                    System.out.println("[ERROR] Jenis Paket tidak valid\n");
                    return;
                }
            }
            daftarPengirim.add(new Pengirim(nama));
            daftarPaketKiriman.add(paket);
            jumlahPengiriman++;
            System.out.println("[OK] Pengiriman Berhasil ditambahkan\n");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    static void tampilkanRekap(){
        System.out.println("============= REKAP PENGIRIMAN =============");
        if(jumlahPengiriman > 0){
            for(int i = 0; i < daftarPengirim.size(); i++){
                Pengirim p = daftarPengirim.get(i);
                PaketKiriman pk = daftarPaketKiriman.get(i);
                
                System.out.println("Pengirim     : " + p.getNama());
                System.out.println("Paket        : " + pk.getNamaPaket());
                System.out.printf("Total Ongkir : Rp. %,.0f%n", pk.hitungTotalHarga());
                System.out.printf("Diskon Ongkir: "); 
                ((DiskonOngkir) pk).cetakInfoDiskon(pk.getHargaPaket());
                System.out.println("-----------------------------------------");
            }
        } else {
            System.out.println("Tidak ada Pengiriman yang terekap");
        }
        System.out.println("============================================");
    }
    
}
