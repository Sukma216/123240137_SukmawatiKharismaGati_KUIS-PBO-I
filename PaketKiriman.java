/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public abstract class PaketKiriman {
	protected String namaPaket;
	protected double ongkirDasar;
	protected double hargaPaket;
	
	public PaketKiriman(String namaPaket, double ongkirDasar, double hargaPaket){
		this.namaPaket = namaPaket;
		this.ongkirDasar = ongkirDasar;
		this.hargaPaket = hargaPaket;
	}
	public String getNamaPaket(){
		return namaPaket;
	}
	public abstract double hitungTotalHarga();
}
