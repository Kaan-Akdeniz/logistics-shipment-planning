package canta;

public abstract class Sevkiyat implements TakipEdilebilir, Fiyatlandirilabilir {

	
	protected static final double AGIRLIK_BIRIM_KATSAYISI =1.2;
	protected static final double HACIM_BIRIM_KATSAYISI =0.8;
	protected static final double MESAFE_BIRIM_KATSAYISI=0.5;
	
	
	
	private String takipNumarasi;
	private Rota rota;
	private double agirlik;
	private double hacim;
	private TasimaTipi tasimaTipi;
	private SevkiyatDurumu durum;
	
	
	
public Sevkiyat (String takipNumarasi, Rota rota, double agirlik, double hacim,
			TasimaTipi tasimaTipi,SevkiyatDurumu durum) {
	setTakipNumarasi(takipNumarasi);
    setRota(rota);
    setAgirlik(agirlik);
    setHacim(hacim);
    setTasimaTipi(tasimaTipi);
    setDurum(durum);
	
}
	
public String getTakipNumarasi() {
	return takipNumarasi;
}

public void setTakipNumarasi (String takipNumarasi) {
	
	if (takipNumarasi== null || takipNumarasi.trim().isEmpty()) {
		
		throw new IllegalArgumentException("Takip numarasi bos olamaz!");
	
	}
	this.takipNumarasi = takipNumarasi.trim();
	
}


public Rota getRota() {
	return rota;
}

public void setRota (Rota rota) {
	if (rota ==null) {
	            throw new IllegalArgumentException("Rota nesnesi null olamaz!");
	}
	this.rota =rota;
   }


public double getAgirlik() {
	
	return agirlik;
}

public void setAgirlik(double agirlik) {
	if (agirlik <=0) {
		
		throw new IllegalArgumentException("Agirlik 0'dan buyuk olmalidir! Girilen: "+agirlik);
	}
	this.agirlik = agirlik;
}
 

public double getHacim() {
	
	return hacim;
}

public void setHacim(double hacim) {
	if (hacim<=0) {
		
		throw new IllegalArgumentException("Hacim 0'dan buyuk olmalidir! Girilen: " + hacim);
	}
	this.hacim=hacim;
}
 

 public TasimaTipi getTasimaTipi() {
	 return tasimaTipi;
 }

 public void setTasimaTipi(TasimaTipi tasimaTipi) {
	 if (tasimaTipi == null) {
		 throw new IllegalArgumentException("Tasima tipi secilmelidir");
	 }
	 this.tasimaTipi=tasimaTipi;
 }

 public SevkiyatDurumu getDurum () {
	 return durum;
 }

 public void setDurum(SevkiyatDurumu durum) {
	 if (durum == null) {
		 throw new IllegalArgumentException("Sevkiyat durumu null olamaz");
	 }
	 this.durum=durum;
 }




 @Override 
 public String takipBilgisiGetir() {
	 
	 return String.format("[Takip No: %s | Durum: %s  | Rota: %s ]", 
			 takipNumarasi,durum,rota.rotaDetaylariGetir());
	  															
 
}
 
@Override
public void durumGuncelle(SevkiyatDurumu yeniDurum){
	SevkiyatDurumu eskiDurum = this.durum;
	setDurum(yeniDurum);
	System.out.printf("BILGI -> [%s] numarali sevkiyatin durumu guncellendi: %s -> %s%n",
            this.takipNumarasi, eskiDurum, this.durum);
		
	}
	


protected double standartBazMaliyetHesapla() {
	
	 return (agirlik * AGIRLIK_BIRIM_KATSAYISI)
             + (hacim * HACIM_BIRIM_KATSAYISI )
             + (rota.getMesafeKm() * MESAFE_BIRIM_KATSAYISI);
	 
}
public abstract void sevkiyatDetaylariniGoster();
 
@Override
public abstract double maliyetHesapla();
}


