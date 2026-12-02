
package canta;

public enum AciliyetSeviyesi {
	
    ERTESI_GUN(1.30, "Ertesi Gun Teslimat"),
    AYNI_GUN(1.75, "Ayni Gun Teslimat"),
    VIP_KURYE(2.20, "VIP / Ozel Kurye");

    private final double carpan;
    private final String aciklama;

    AciliyetSeviyesi(double carpan, String aciklama) {
        this.carpan = carpan;
        this.aciklama = aciklama;
    }

    public double getCarpan() {
        return carpan;
    }

    public String getAciklama() {
    	
        return aciklama;
        
    }
}