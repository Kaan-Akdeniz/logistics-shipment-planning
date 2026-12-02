
package canta;


public class SogukZincirSevkiyat extends Sevkiyat {

    private static final double SOGUTMA_ACILIS_BEDELI = 100.0;
    private static final double AGIRLIK_SOGUTMA_KATSAYISI = 0.50;
    private static final double MESAFE_SOGUTMA_KATSAYISI = 0.30;
    private static final double DERIN_DONDURMA_CARPANI = 1.25;

    private double hedefSicaklik;

    
    public SogukZincirSevkiyat(String takipNumarasi, Rota rota, double agirlik, double hacim,
                               TasimaTipi tasimaTipi, SevkiyatDurumu durum, double hedefSicaklik) {
        super(takipNumarasi, rota, agirlik, hacim, tasimaTipi, durum);
        setHedefSicaklik(hedefSicaklik);
    }

    public double getHedefSicaklik() {
        return hedefSicaklik;
    }


   
    public void setHedefSicaklik(double hedefSicaklik) {
        if (hedefSicaklik < -80.0 || hedefSicaklik > 25.0) {
            throw new IllegalArgumentException(
                    "Hedef sicaklik soguk zincir standartlari (-80 C ile +25 C) disinda: " + hedefSicaklik);
        }
        this.hedefSicaklik = hedefSicaklik;
    }

    
    public double sogutmaBedeliHesapla() {
        double sogutmaBedeli = SOGUTMA_ACILIS_BEDELI
                + (getAgirlik() * AGIRLIK_SOGUTMA_KATSAYISI)
                + (getRota().getMesafeKm() * MESAFE_SOGUTMA_KATSAYISI);

        if (hedefSicaklik < 0) {
            sogutmaBedeli *= DERIN_DONDURMA_CARPANI;
        }
        return sogutmaBedeli;
    }

   
    @Override
    public double maliyetHesapla() {
        return standartBazMaliyetHesapla() + sogutmaBedeliHesapla();
    }

    
    @Override
    public void sevkiyatDetaylariniGoster() {
        String derinDondurmaNotu = (hedefSicaklik < 0) ? " (Derin Dondurma +%25 Dahil)" : "";
        System.out.println("------------------------------------------------------------");
        System.out.println("SEVKIYAT TIPI   : SOGUK ZINCIR SEVKIYAT [ISI KONTROLLU]");
        System.out.printf("UYARI           : Kargo kabini surekli %.1f °C sicaklikta tutulmalidir!%n", hedefSicaklik);
        System.out.println("Takip Numarasi  : " + getTakipNumarasi());
        System.out.println("Rota Bilgisi    : " + getRota().rotaDetaylariGetir());
        System.out.println("Tasima Tipi     : " + getTasimaTipi());
        System.out.println("Durum           : " + getDurum());
        System.out.printf("Fiziksel Boyut  : %.2f kg | %.2f desi%n", getAgirlik(), getHacim());
        System.out.printf("Sogutma Bedeli  : %.2f TL%s%n", sogutmaBedeliHesapla(), derinDondurmaNotu);
        System.out.printf("Toplam Maliyet  : %.2f TL%n", maliyetHesapla());
        System.out.println("------------------------------------------------------------");
    }
}