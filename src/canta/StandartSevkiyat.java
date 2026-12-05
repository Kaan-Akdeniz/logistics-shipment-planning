package canta;

public class StandartSevkiyat extends Sevkiyat {

	public StandartSevkiyat(String takipNumarasi, Rota rota, double agirlik, double hacim,
            TasimaTipi tasimaTipi, SevkiyatDurumu durum) {
		super(takipNumarasi, rota, agirlik, hacim, tasimaTipi, durum);
	}
	
	
	@Override
    public double maliyetHesapla() {
        return standartBazMaliyetHesapla();
    }
	

	@Override
    public void sevkiyatDetaylariniGoster() {
        System.out.println("------------------------------------------------------------");
        System.out.println("SEVKIYAT TIPI   : STANDART SEVKIYAT");
        System.out.println("Takip Numarasi  : " + getTakipNumarasi());
        System.out.println("Rota Bilgisi    : " + getRota().rotaDetaylariGetir());
        System.out.println("Tasima Tipi     : " + getTasimaTipi());
        System.out.println("Durum           : " + getDurum());
        System.out.printf("Fiziksel Boyut  : %.2f kg | %.2f desi%n", getAgirlik(), getHacim());
        System.out.printf("Toplam Maliyet  : %.2f TL%n", maliyetHesapla());
        System.out.println("------------------------------------------------------------");
    }


}
