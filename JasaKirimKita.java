/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jasakirimkita;

import java.util.Scanner;
import java.util.ArrayList;

public class JasaKirimKita {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int menu;
		ArrayList<Pengirim> daftarPengirim = new ArrayList<>();
		ArrayList<PaketKiriman> daftarKiriman = new ArrayList<>();
		
		do {
			System.out.println("=== SISTEM PENGIRIMAN PAKET -JasaKirimKita ===");
			System.out.println("1. Tambah Pengiriman");
			System.out.println("2. Keluar");
			System.out.println("Pilih menu : ");
			menu = input.nextInt();
			input.nextLine();
			
				if(menu == 1) {
					try {
						System.out.println("--- Data Pengirim ---");
						System.out.println("Nama : ");
						String nama = input.nextLine();
						
						System.out.println("--- Data Paket ---");
						System.out.println("Harga Paket/Barang  : ");
						double hargaPaket = input.nextDouble();
						if(hargaPaket <= 0){
							throw new DataKirimTidakValidException("Harga Paket harus lebih besar dari 0");
						}
						
						input.nextLine();
						System.out.println("Ongkos Kirim Dasar : ");
						double ongkirDasar = input.nextDouble();
						System.out.println("Jenis Pengiriman : ");
						System.out.println("1. Reguler");
						System.out.println("2. Ekspress");
						System.out.println("3. SameDay");
						System.out.println("Pilih : ");
						int jenis = input.nextInt();
						input.nextLine();
						
						PaketKiriman paket;
						
						if(jenis == 1 ) {
							paket = new KirimReguler(ongkirDasar);
						} else if (jenis == 2) {
							paket = new KirimEkspress(ongkirDasar);
						} else {
							paket = new KirimSameDay(ongkirDasar);
						}
						
						Pengirim pengirim = new Pengirim(nama, nama);
						
						daftarPengirim.add(pengirim);
						daftarKiriman.add(paket);
						
						if(paket instanceof DiskonOngkir){
							((DiskonOngkir) paket).cetakInfoDiskon();
						}
						
					} catch (DataKirimTidakValidException e) {
						System.out.println("Error : " + e.getMessage());
					}
				}
		}while(menu != 2);
		System.out.println("===== REKAP PENGIRIMAN ===");
		for (int i = 0 ; i < daftarKiriman.size(); i++){
			Pengirim p = daftarPengirim.get(i);
			PaketKiriman pk = daftarKiriman.get(i);
			
			System.out.println("Pengirim : " + p.getNama()) ;
			System.out.println("Paket : " + pk.namaPaket);
			System.out.println("Total Ongkir :  " + pk.hitungTotalHarga() );
			if(pk instanceof DiskonOngkir){
				((DiskonOngkir) pk).cetakInfoDiskon();
				System.out.println();
			}
			System.out.println("Terima Kasih");
		}
		// TODO code application logic here
	}
	
}
