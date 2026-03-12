/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class KirimSameDay extends PaketKiriman implements DiskonOngkir {

    public KirimSameDay(double ongkirDasar, double hargaPaket) throws DataKirimTidakValidException {
        super("Kirim SameDay", ongkirDasar, hargaPaket);
    }

    protected boolean dapatDiskon = false;
    protected double diskon = 0;

    @Override
   
    public double hitungTotalHarga() {
        if(hargaPaket < 30000){
            return ongkirDasar + 10000;
        } else if(hargaPaket >= 30000 && hargaPaket < 40000){
            diskon = ongkirDasar;
            return ongkirDasar - diskon + 10000;
        } else {
            diskon = 40000;
            if(ongkirDasar < 40000){
                diskon = ongkirDasar;
            }
            return ongkirDasar - diskon + 10000;
        }
    }

    @Override
    public void cetakInfoDiskon(double hargaPaket) {
        if(hargaPaket < 30000){
            System.out.println("Tidak memenuhi syarat diskon");
        } else{
            System.out.println("Diskon : Rp. " + diskon + ", bayar ongkos kirim Rp. " + (ongkirDasar - diskon + 10000));
        }
    }
    
}
