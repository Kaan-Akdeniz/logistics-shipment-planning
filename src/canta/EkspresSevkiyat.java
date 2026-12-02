
package canta;


public class EkspresSevkiyat extends Sevkiyat {

    private AciliyetSeviyesi aciliyetSeviyesi;

   
   
    public EkspresSevkiyat(String takipNumarasi, Rota rota, double agirlik, double hacim,
                           TasimaTipi tasimaTipi, SevkiyatDurumu durum,
                           AciliyetSeviyesi aciliyetSeviyesi) {
        super(takipNumarasi, rota, agirlik, hacim, tasimaTipi, durum);
        setAciliyetSeviyesi(aciliyetSeviyesi);
    }

    public AciliyetSeviyesi getAciliyetSeviyesi() {
        return aciliyetSeviyesi;
    }

    public void setAciliyetSeviyesi(AciliyetSeviyesi aciliyetSeviyesi) {
        if (aciliyetSeviyesi == null) {
            throw new IllegalArgumentException("Aciliyet seviyesi secilmelidir!");
        }
        this.aciliyetSeviyesi = aciliyetSeviyesi;
    }

    
    @Override
    public double maliyetHesapla() {
        return standartBazMaliyetHesapla() * aciliyetSeviyesi.getCarpan();
        
    }

 
    @Override
    public void sevkiyatDetaylariniGoster() {
    	
        System.out.println("------------------------------------------------------------");
        System.out.println("SEVKIYAT TIPI   : EKSPRES SEVKIYAT (ONCELIKLI TESLIMAT)");
        System.out.println("Takip Numarasi  : " + getTakipNumarasi());
        System.out.println("Rota Bilgisi    : " + getRota().rotaDetaylariGetir());
        System.out.println("Tasima Tipi     : " + getTasimaTipi());
        System.out.println("Durum           : " + getDurum());
        System.out.printf("Fiziksel Boyut  : %.2f kg | %.2f desi%n", getAgirlik(), getHacim());
        System.out.printf("Aciliyet Paketi : %s (Carpan: x%.2f)%n",
                aciliyetSeviyesi.getAciklama(), aciliyetSeviyesi.getCarpan());
        System.out.printf("Toplam Maliyet  : %.2f TL%n", maliyetHesapla());
        System.out.println("------------------------------------------------------------");
        
    }
}