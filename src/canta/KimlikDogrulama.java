
package canta;

import java.util.Scanner;


public class KimlikDogrulama {

    private final String kayitliKullaniciAdi = "admin";
    private final String kayitliSifre = "1234";
    private static final int MAKSIMUM_DENEME = 3;

   
    public boolean girisYap(Scanner scanner) {
        System.out.println("============================================================");
        System.out.println("        LOJISTIK SEVKIYAT SISTEMI - PERSONEL GIRISI         ");
        System.out.println("============================================================");

        for (int kalanHak = MAKSIMUM_DENEME; kalanHak > 0; kalanHak--) {
            System.out.print("Kullanici Adi : ");
            String girilenKullanici = scanner.nextLine().trim();

            System.out.print("Sifre         : ");
            String girilenSifre = scanner.nextLine().trim();

            if (kayitliKullaniciAdi.equals(girilenKullanici) && kayitliSifre.equals(girilenSifre)) {
                System.out.println("\nGiris basarili! Hos geldiniz, " + girilenKullanici + ".\n");
                return true;
            } else {
                System.out.println("HATALI GIRIS! Kalan deneme hakkiniz: " + (kalanHak - 1) + "\n");
            }
        }

        System.out.println("3 kez hatali giris yaptiniz. Guvenlik nedeniyle sistem kapatiliyor...");
        return false;
    }
}