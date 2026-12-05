package canta;

public class Rota {

    private String cikisNoktasi;
    private String varisNoktasi;
    private double mesafeKm;

    public Rota(String cikisNoktasi, String varisNoktasi, double mesafeKm) {
        setCikisNoktasi(cikisNoktasi);
        setVarisNoktasi(varisNoktasi);
        setMesafeKm(mesafeKm);
    }

    public String getCikisNoktasi() {
        return cikisNoktasi;
    }

    public void setCikisNoktasi(String cikisNoktasi) {
        if (cikisNoktasi == null || cikisNoktasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Cikis noktasi bos olamaz!");
        }
        this.cikisNoktasi = cikisNoktasi.trim();
    }

    public String getVarisNoktasi() {
        return varisNoktasi;
    }

    public void setVarisNoktasi(String varisNoktasi) {
        if (varisNoktasi == null || varisNoktasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Varis noktasi bos olamaz!");
        }
        this.varisNoktasi = varisNoktasi.trim();
    }

    public double getMesafeKm() {
        return mesafeKm;
    }

    public void setMesafeKm(double mesafeKm) {
        if (mesafeKm <= 0) {
            throw new IllegalArgumentException("Mesafe 0'dan buyuk olmalidir! Girilen: " + mesafeKm);
        }
        this.mesafeKm = mesafeKm;
    }

    public String rotaDetaylariGetir() {
        return String.format("%s -> %s (%.1f km)", cikisNoktasi, varisNoktasi, mesafeKm);
    }
}