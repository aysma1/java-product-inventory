package paket;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class main_2346 {
	
	static ArrayList<Beverages_2346> icecekler = new ArrayList<>();
    static ArrayList<Condiments_2346> cesniler = new ArrayList<>();
    static ArrayList<Confections_2346> sekerlemeler = new ArrayList<>();
    static ArrayList<DairyProducts_2346> sutUrunleri = new ArrayList<>();
    static ArrayList<Cereals_2346> tahillar = new ArrayList<>();
    
	public static void main(String[] args) throws IOException {

		boolean cikis = true;
		Scanner scanner = new Scanner(System.in);
		
		dosyaOku_2346.ListeleriOlustur(icecekler, cesniler, sekerlemeler, sutUrunleri, tahillar);
		
		while(cikis) {
			
			System.out.println("\n1: Stok miktari 50'den fazla olan urunlere zam \r\n"
					+ "2: Stok miktari 30'dan az olan urunlere indirim \r\n"
					+ "3. En pahali icecegin detayini gosterir \r\n"
					+ "4. En pahali sut urununun detayini gosterir \r\n"
					+ "5. Fiyati 20'den yuksek icecegin stokunu degistir \r\n"
					+ "6. Fiyati 20'den yuksek sut urununun stokunu degistir \r\n"
					+ "7. Secilen icecegin birim agirligini degistir \r\n"
					+ "8. Secilen sut urununun birim agirligini degistir \r\n"
					+ "9. Secilen icecegin stokuna 5 eklenir \r\n"
					+ "10. Secilen sut urununun stokuna 5 eklenir \r\n"
					+ "11. Cikis");
			
			System.out.println("\nSecim yapiniz: ");
			int secim = scanner.nextInt();

			double max = 0;
			
			switch(secim) {
				case 1:
					System.out.println("Uygulanacak zam %si seciniz");
					int zam = scanner.nextInt();
					System.out.println();
					for(Beverages_2346 icecek : icecekler) {
						icecek.StokMiktarinaZam(zam);
					}
					System.out.println();
					System.out.println();
					for(Condiments_2346 cesni : cesniler) {
						cesni.StokMiktarinaZam(zam);
					}
					System.out.println();
					System.out.println();
					for(Confections_2346 sekerleme : sekerlemeler) {
						sekerleme.StokMiktarinaZam(zam);
					}
					System.out.println();
					System.out.println();
					for(DairyProducts_2346 sut : sutUrunleri) {
						sut.StokMiktarinaZam(zam);
					}
					System.out.println();
					System.out.println();
					for(Cereals_2346 tahil : tahillar) {
						tahil.StokMiktarinaZam(zam);
					}
					System.out.println();
					break;
					
					
				case 2:
					
					System.out.println("Uygulanacak indirim %si seciniz");
					int indirim = scanner.nextInt();
					for(Beverages_2346 icecek : icecekler) {
						icecek.UruneIndirim(indirim);
					}
					System.out.println();
					System.out.println();
					for(Condiments_2346 cesni : cesniler) {
						cesni.UruneIndirim(indirim);
					}
					System.out.println();
					System.out.println();
					for(Confections_2346 sekerleme : sekerlemeler) {
						sekerleme.UruneIndirim(indirim);
					}
					System.out.println();
					System.out.println();
					for(DairyProducts_2346 sut : sutUrunleri) {
						sut.UruneIndirim(indirim);
					}
					System.out.println();
					System.out.println();
					for(Cereals_2346 tahil : tahillar) {
						tahil.UruneIndirim(indirim);
					}
					
					break;
					
					
				case 3:

					for(Beverages_2346 urun : icecekler) {
						if(urun.birimFiyat > max) max = urun.birimFiyat;
					}
					for(Beverages_2346 urun : icecekler) {
						if(urun.birimFiyat == max) {
							urun.detayGoster();
						}
					}
					
					break;
					
					
				case 4:
					
					for(DairyProducts_2346 urun : sutUrunleri) {
						if(urun.birimFiyat > max) max = urun.birimFiyat;
					}
					for(DairyProducts_2346 urun : sutUrunleri) {
						if(urun.birimFiyat == max) {
							urun.detayGoster();
						}
					}
					
					break;
					
					
				case 5:
					
					for(Beverages_2346 urun : icecekler) {
						if(urun.birimFiyat > 20) urun.stokDegis();
						else System.out.println("Seçilen ürün: " + urun.adi + "\tFiyat secilen fiyattan ucuz, Stok degismedi.");
					}
					
					break;
					
					
				case 6:
					
					for(DairyProducts_2346 urun : sutUrunleri) {
						if(urun.birimFiyat > 20) urun.stokDegis();
						else System.out.println("Seçilen ürün: " + urun.adi + "\tFiyat secilen fiyattan ucuz, Stok degismedi.");
					}
					
					break;
					
					
				case 7:
					
					System.out.println("Icecek adi giriniz.(Ornek: Chai)");
					scanner.nextLine();
					String icecek1 = scanner.nextLine();
					boolean buldu1 = false;
					
					for(Beverages_2346 urun : icecekler) {
						if(urun.adi.contains(icecek1)) {
							urun.BAgirlikDegis();
							buldu1 = true;
							break;
						}
					}
					if (!buldu1) System.out.println("Icecek bulunamadi.");
					break;
					
					
				case 8:
					
					System.out.println("Sut urunu adi giriniz.(Ornek: Mishi Kobe Niku)");
					scanner.nextLine();
					String sut1 = scanner.nextLine();
					boolean buldu2 = false;
					
					for(DairyProducts_2346 urun : sutUrunleri) {
						if(urun.adi.contains(sut1)) {
							urun.BAgirlikDegis();
							buldu2 = true;
							break;
						}
					}
					if (!buldu2) System.out.println("Sut urunu bulunamadi.");
					break;
					
					
				case 9:

					System.out.println("Icecek adi giriniz.(Ornek: Chai)");
					scanner.nextLine();
					String icecek2 = scanner.nextLine();
					boolean buldu3 = false;
					
					for(Beverages_2346 urun : icecekler) {
						if(urun.adi.contains(icecek2)) {
							urun.stokEkle();
							buldu3 = true;
							break;
						}
					}
					if(!buldu3) System.out.println("Icecek bulunamadi.");
					break;
					
					
				case 10:

					System.out.println("Sut urunu adi giriniz.(Ornek: Mishi Kobe Niku)");
					scanner.nextLine();
					String sut2 = scanner.nextLine();
					boolean buldu4 = false;
					
					for(DairyProducts_2346 urun : sutUrunleri) {
						if(urun.adi.contains(sut2)) {
							urun.stokEkle();
							buldu4 = true;
							break;
						}
					}
					if(!buldu4) System.out.println("Sut urunu bulunamadi.");
					break;
					
					
				case 11:
					System.out.println("\nCikis yapildi. ");
					cikis = false;
					break;
			}
		}
	}
}
