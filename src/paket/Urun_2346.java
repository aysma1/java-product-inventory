package paket;

public abstract class Urun_2346 {

	public String adi;
	public int kategoriIndex;
	public String birimAgirligi;
	public double birimFiyat;
    public int stokMiktari;

    public Urun_2346(String adi, int kategoriIndex, String birimAgirligi, double birimFiyat, int stokMiktari) {
        this.adi = adi;
        this.kategoriIndex = kategoriIndex;
        this.birimAgirligi = birimAgirligi;
        this.birimFiyat = birimFiyat;
        this.stokMiktari = stokMiktari;
    }

    public void StokMiktarinaZam(int zamMiktari) {
        if (stokMiktari > 50) {
            System.out.println("Seçilen ürün: " + adi + "\tEski fiyatı: " + birimFiyat);
            birimFiyat += (birimFiyat * zamMiktari) / 100.0;
            System.out.println("Seçilen ürün: " + adi + "\tYeni fiyatı: " + birimFiyat);
        } else {
            System.out.println("Seçilen ürün: " + adi + "\tStok secilen birimden az, zam uygulanamadı.");
        }
    }
    
    public void UruneIndirim(int indirimOrani) {
        if (stokMiktari < 30) {
            System.out.println("Seçilen ürün: " + adi + "\tEski fiyatı: " + birimFiyat);
            birimFiyat -= (birimFiyat * indirimOrani) / 100.0;
            System.out.println("Seçilen ürün: " + adi + "\tYeni fiyatı: " + birimFiyat);
        } else {
            System.out.println("Seçilen ürün: " + adi + "\tStok secilen birimden fazla, indirim uygulanamadı.");
        }
    }
}
