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
	private static int counter = 1;
	
	private String idPengirim;
	private String nama;
	
	public Pengirim(String idPengirim, String nama) {
		this.idPengirim = String.format("P%03d", counter++);
		this.nama = nama;
	}
	public String getIdPelanggan (){
		return idPengirim;
	}
	public String getNama(){
		return nama;
	}
}
