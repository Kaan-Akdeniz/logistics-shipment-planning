package canta;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class LojistikYoneticisi {

 private List<Sevkiyat> sevkiyatListesi = new ArrayList<>();


public void sevkiyatEkle(Sevkiyat sevkiyat) {
        if (sevkiyat == null) {
            throw new IllegalArgumentException("Eklenecek sevkiyat nesnesi null olamaz!");
        }
        if (takipNumarasinaGoreBul(sevkiyat.getTakipNumarasi()) != null) {
            throw new IllegalArgumentException(
                    "Bu takip numarasi zaten kayitli: " + sevkiyat.getTakipNumarasi());
        }
        sevkiyatListesi.add(sevkiyat);
        System.out.println("SISTEM -> Yeni sevkiyat kaydedildi: " + sevkiyat.getTakipNumarasi());
    }

 
 public void tumSevkiyatlariListele() {
     if (sevkiyatListesi.isEmpty()) {
         System.out.println("Listelenecek kayitli sevkiyat bulunmamaktadir.");
         return;
     }
     System.out.println("\n================ TUM SEVKIYATLAR LISTESI ================");
     for (Sevkiyat sevkiyat : sevkiyatListesi) {
         sevkiyat.sevkiyatDetaylariniGoster();
     }
 }

 
 public double toplamGelirHesapla() {
     double toplamGelir = 0.0;
     for (Sevkiyat sevkiyat : sevkiyatListesi) {
         if (sevkiyat.getDurum() != SevkiyatDurumu.IPTAL) {
             toplamGelir += sevkiyat.maliyetHesapla();
         }
     }
     return toplamGelir;
 }

 
 public Sevkiyat takipNumarasinaGoreBul(String takipNo) {
     if (takipNo == null || takipNo.trim().isEmpty()) {
         return null;
     }
     for (Sevkiyat sevkiyat : sevkiyatListesi) {
         if (sevkiyat.getTakipNumarasi().equalsIgnoreCase(takipNo.trim())) {
             return sevkiyat;
         }
     }
     return null;
 }

 
 public List<Sevkiyat> getSevkiyatListesi() {
     return Collections.unmodifiableList(sevkiyatListesi);
 }
}