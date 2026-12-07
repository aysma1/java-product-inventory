package paket;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class dosyaOku_2346 {

	public static void ListeleriOlusturCagir(ArrayList<Beverages_2346> icecekler, ArrayList<Condiments_2346> cesniler, ArrayList<Confections_2346> sekerlemeler, ArrayList<DairyProducts_2346> sutUrunleri, ArrayList<Cereals_2346> tahillar) throws IOException {
		ListeleriOlustur(icecekler, cesniler, sekerlemeler, sutUrunleri, tahillar);
	}
	
	public static void ListeleriOlustur (ArrayList<Beverages_2346> icecekler, ArrayList<Condiments_2346> cesniler, ArrayList<Confections_2346> sekerlemeler, ArrayList<DairyProducts_2346> sutUrunleri, ArrayList<Cereals_2346> tahillar) throws IOException {
			
		FileReader fileReader = new FileReader ("Urun.txt");
		try (BufferedReader br = new BufferedReader(fileReader)) {
			String satir;
			
			br.readLine();
			
			while((satir = br.readLine()) != null) {
				
				String[] kelime = satir.trim().split("\\t");
				
				String adi = kelime[0];
			    int kategoriIndex = Integer.parseInt(kelime[1].trim());
			    String birimAgirligi = kelime[2];
			    double birimFiyat = Double.parseDouble(kelime[3]);
			    int stokMiktari = Integer.parseInt(kelime[4]);
				
			    if(kategoriIndex == 1) icecekler.add(new Beverages_2346(adi, kategoriIndex, birimAgirligi, birimFiyat, stokMiktari));
			    if(kategoriIndex == 2) cesniler.add(new Condiments_2346(adi, kategoriIndex, birimAgirligi, birimFiyat, stokMiktari));
			    if(kategoriIndex == 3) sekerlemeler.add(new Confections_2346(adi, kategoriIndex, birimAgirligi, birimFiyat, stokMiktari));
			    if(kategoriIndex == 4) sutUrunleri.add(new DairyProducts_2346(adi, kategoriIndex, birimAgirligi, birimFiyat, stokMiktari));
			    if(kategoriIndex == 5) tahillar.add(new Cereals_2346(adi, kategoriIndex, birimAgirligi, birimFiyat, stokMiktari));
			}
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
	}
}
