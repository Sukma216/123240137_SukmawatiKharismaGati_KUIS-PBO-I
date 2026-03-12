/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class KirimReguler extends PaketKiriman {
	public KirimReguler(double ongkirDasar) throws DataKirimTidakValidException{
		super("Kirim Reguler", ongkirDasar, hargaPaket);
	}
	@Override 
	public double hitungTotalHarga(){
		return ongkirDasar;
	}
	
}
