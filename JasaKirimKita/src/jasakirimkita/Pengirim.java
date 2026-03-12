/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class Pengirim {
    private String idPengirim;
    private String nama;
    
    public Pengirim(String nama){
        int counter = 0;
        this.idPengirim = String.format("P%03d", counter+1);
        this.nama = nama;
    }
    
    public String getIdPengirim(){
        return idPengirim;
    }
    
    public String getNama(){
        return nama;
    }
}
