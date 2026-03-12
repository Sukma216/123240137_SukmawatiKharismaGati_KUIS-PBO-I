/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class KirimSameDay extends PaketKiriman  implements DiskonOngkir{
	public KirimSameDay(double ongkirDasar) throws DataKirimTidakValidException{
		super("Kirim SameDay", ongkirDasar);
	}
	@Override 
	public double hitungTotalHarga(){
		return ongkirDasar + 5000;
	}
	@Override
	public void cetakInfoDiskon(){
		System.out.println("Diskon Ongkir :  bayar ongkos kirim  Rp5000");
	}
}
