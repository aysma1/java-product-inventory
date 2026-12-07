package paket;

import java.util.ArrayList;
import java.util.Scanner;

public class DairyProducts_2346 extends Urun_2346 implements IUrun_2346 {
	
	public DairyProducts_2346 (String adi, int kategoriIndex, String birimAgirligi, double birimFiyat, int stokMiktari) {
        super(adi, kategoriIndex, birimAgirligi, birimFiyat, stokMiktari);
	}

	@Override
	public void detayGoster() {
		System.out.println("En pahali sut urununun detaylari: ");
		System.out.println("Adi: " + adi + "\nBirim Agirligi: " + birimAgirligi + "\nBirim Fiyati: " + birimFiyat + "\nStok Miktari: " + stokMiktari);
	}

	@Override
	public void stokDegis() {
		System.out.println("Adi: " + adi + "\tEski stok: " + stokMiktari);
	
		Scanner scanner = new Scanner(System.in);
		System.out.println("Yeni stok soyleyiniz.");
		int yeniStok = scanner.nextInt();
		stokMiktari = yeniStok;
		
		System.out.println("Adi: " + adi + "\tYeni stok: " + stokMiktari);
	}

	@Override
	public void BAgirlikDegis() {
		System.out.println("Adi: " + adi + "\tEski birim agirligi: " + birimAgirligi);
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Yeni birim agirligi giriniz. ");
		String yeniBAgirligi = scanner.nextLine();
		birimAgirligi = yeniBAgirligi;
		
		System.out.println("Adi: " + adi + "\tYeni birim agirligi: " + birimAgirligi);
	}

	@Override
	public void stokEkle() {
		System.out.println("Adi: " + adi + "\tEski stok miktari: " + stokMiktari);
		stokMiktari += 5;	
		System.out.println("Adi: " + adi + "\tYeni stok miktari: " + stokMiktari);
	}
}
