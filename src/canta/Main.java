
package canta;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        KimlikDogrulama girisSistemi = new KimlikDogrulama();

       
        if (!girisSistemi.girisYap(scanner)) {
            scanner.close();
            return;
        }

        LojistikYoneticisi yonetici = new LojistikYoneticisi();
        
        boolean devam = true;

  
        
        while (devam) {
            menuyuYazdir();
            int secim = tamSayiAl(scanner, "Seciminiz (1-6): ");

            switch (secim) {
                case 1:
                    yeniSevkiyatOlustur(scanner, yonetici);
                    break;
                case 2:
                    yonetici.tumSevkiyatlariListele();
                    break;
                case 3:
                    takipNoIleSorgula(scanner, yonetici);
                    break;
                case 4:
                    sevkiyatDurumuGuncelle(scanner, yonetici);
                    break;
                case 5:
                    System.out.printf("%n>>> SIRKET TOPLAM BEKLENEN GELIRI: %.2f TL <<<%n",
                            yonetici.toplamGelirHesapla());
                    break;
                case 6:
                    System.out.println("Sistemden cikis yapiliyor. Iyi calismalar!");
                    devam = false;
                    break;
                default:
                    System.out.println("UYARI: Lutfen 1 ile 6 arasinda gecerli bir secim yapiniz.");
            }
        }

        scanner.close();
    }

    private static void menuyuYazdir() {
        System.out.println("\n==================== ANA MENU ====================");
        System.out.println("1. Yeni Sevkiyat Ekle (Standart / Ekspres / Soguk Zincir)");
        System.out.println("2. Tum Sevkiyatlari Listele");
        System.out.println("3. Takip Numarasi ile Sevkiyat Sorgula");
        System.out.println("4. Sevkiyat Durumu Guncelle");
        System.out.println("5. Toplam Geliri Goruntule");
        System.out.println("6. Cikis");
        System.out.println("==================================================");
    }

    private static void yeniSevkiyatOlustur(Scanner scanner, LojistikYoneticisi yonetici) {
        System.out.println("\n--- YENI SEVKIYAT KAYDI ---");
        System.out.println("Sevkiyat Turunu Seciniz:");
        System.out.println("1 - Standart Sevkiyat");
        System.out.println("2 - Ekspres Sevkiyat");
        System.out.println("3 - Soguk Zincir Sevkiyat");
        int turSecimi = tamSayiAl(scanner, "Tur (1-3): ");

        if (turSecimi < 1 || turSecimi > 3) {
            System.out.println("HATA: Gecersiz sevkiyat turu!");
            return;
        }

        try {
            System.out.print("Takip Numarasi (Orn: TR-1001) : ");
            String takipNo = scanner.nextLine().trim();

            System.out.print("Cikis Noktasi (Orn: Istanbul) : ");
            String cikis = scanner.nextLine().trim();

            System.out.print("Varis Noktasi (Orn: Ankara)   : ");
            String varis = scanner.nextLine().trim();

            double mesafe = ondalikliSayiAl(scanner, "Mesafe (km)    : ");
            double agirlik = ondalikliSayiAl(scanner, "Agirlik (kg)  : ");
            double hacim = ondalikliSayiAl(scanner, "Hacim (desi)    : ");

            TasimaTipi tasimaTipi = tasimaTipiSec(scanner);
            Rota rota = new Rota(cikis, varis, mesafe);

            Sevkiyat yeniSevkiyat;

            if (turSecimi == 1) {
                yeniSevkiyat = new StandartSevkiyat(
                        takipNo, rota, agirlik, hacim, tasimaTipi, SevkiyatDurumu.HAZIRLANIYOR);
            } else if (turSecimi == 2) {
                AciliyetSeviyesi aciliyet = aciliyetSeviyesiSec(scanner);
                yeniSevkiyat = new EkspresSevkiyat(
                        takipNo, rota, agirlik, hacim, tasimaTipi, SevkiyatDurumu.HAZIRLANIYOR, aciliyet);
            } else {
                double hedefSicaklik = ondalikliSayiAl(scanner, "Hedef Sicaklik (-80 ile +25 C): ");
                yeniSevkiyat = new SogukZincirSevkiyat(
                        takipNo, rota, agirlik, hacim, tasimaTipi, SevkiyatDurumu.HAZIRLANIYOR, hedefSicaklik);
            }

            yonetici.sevkiyatEkle(yeniSevkiyat);
            System.out.printf("Tahmini Sevkiyat Maliyeti: %.2f TL%n", yeniSevkiyat.maliyetHesapla());

        } catch (IllegalArgumentException e) {
            System.out.println("KAYIT BASARISIZ (Dogrulama Hatasi): " + e.getMessage());
        }
    }

    private static TasimaTipi tasimaTipiSec(Scanner scanner) {
        System.out.println("Tasima Tipi: 1-KARAYOLU | 2-HAVAYOLU | 3-DENIZYOLU");
        while (true) {
            int secim = tamSayiAl(scanner, "Tasima Tipi Secimi (1-3): ");
            switch (secim) {
                case 1: return TasimaTipi.KARAYOLU;
                case 2: return TasimaTipi.HAVAYOLU;
                case 3: return TasimaTipi.DENIZYOLU;
                default: System.out.println("Lutfen 1, 2 veya 3 giriniz.");
            }
        }
    }

    private static AciliyetSeviyesi aciliyetSeviyesiSec(Scanner scanner) {
        System.out.println("Aciliyet Seviyesi Seciniz:");
        System.out.println("1 - Ertesi Gun Teslimat (x1.30)");
        System.out.println("2 - Ayni Gun Teslimat   (x1.75)");
        System.out.println("3 - VIP / Ozel Kurye    (x2.20)");
        while (true) {
            int secim = tamSayiAl(scanner, "Aciliyet Secimi (1-3): ");
            switch (secim) {
                case 1: return AciliyetSeviyesi.ERTESI_GUN;
                case 2: return AciliyetSeviyesi.AYNI_GUN;
                case 3: return AciliyetSeviyesi.VIP_KURYE;
                default: System.out.println("Lutfen 1, 2 veya 3 giriniz.");
            }
        }
    }

    private static void takipNoIleSorgula(Scanner scanner, LojistikYoneticisi yonetici) {
        System.out.print("\nSorgulanacak Takip Numarasi: ");
        String takipNo = scanner.nextLine().trim();
        Sevkiyat bulunan = yonetici.takipNumarasinaGoreBul(takipNo);

        if (bulunan != null) {
            System.out.println("Bulunan Kayit: " + bulunan.takipBilgisiGetir());
            bulunan.sevkiyatDetaylariniGoster();
        } else {
            System.out.println("HATA: '" + takipNo + "' numarali sevkiyat bulunamadi.");
        }
    }

    private static void sevkiyatDurumuGuncelle(Scanner scanner, LojistikYoneticisi yonetici) {
        System.out.print("\nDurumu Guncellenecek Takip Numarasi: ");
        String takipNo = scanner.nextLine().trim();
        Sevkiyat bulunan = yonetici.takipNumarasinaGoreBul(takipNo);

        if (bulunan == null) {
            System.out.println("HATA: '" + takipNo + "' numarali sevkiyat bulunamadi.");
            return;
        }

        System.out.println("Mevcut Durum: " + bulunan.getDurum());
        System.out.println("Yeni Durum Seciniz: 1-HAZIRLANIYOR | 2-YOLDA | 3-DAGITIMDA | 4-TESLIM_EDILDI | 5-IPTAL");
        int durumSecim = tamSayiAl(scanner, "Seciminiz (1-5): ");

        SevkiyatDurumu yeniDurum;
        switch (durumSecim) {
            case 1: yeniDurum = SevkiyatDurumu.HAZIRLANIYOR; break;
            case 2: yeniDurum = SevkiyatDurumu.YOLDA; break;
            case 3: yeniDurum = SevkiyatDurumu.DAGITIMDA; break;
            case 4: yeniDurum = SevkiyatDurumu.TESLIM_EDILDI; break;
            case 5: yeniDurum = SevkiyatDurumu.IPTAL; break;
            default:
                System.out.println("HATA: Gecersiz durum secimi!");
                return;
        }

        bulunan.durumGuncelle(yeniDurum);
    }

   

    private static int tamSayiAl(Scanner scanner, String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("UYARI: Lutfen gecerli bir tam sayi giriniz!");
            }
        }
    }

    private static double ondalikliSayiAl(Scanner scanner, String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("UYARI: Lutfen gecerli bir sayisal deger giriniz!");
            }
        }
    }
}