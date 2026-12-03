package ekstra;

import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Kaç müşteri kabul edilsin? (menüler için çıkış = \".\"");
		byte müşteriSayısı = scanner.nextByte();
		boolean müşteriBulundu = false;
		String ad[] = new String[müşteriSayısı];
		String şifre[] = new String[müşteriSayısı];
		float bakiye[] = new float[müşteriSayısı];
		float mevduatBakiye[] = new float[müşteriSayısı];
		byte müşteriNumarası;

		System.out.println("Adınızı giriniz.");
		String adGiriş = scanner.next();
		String şifreGiriş = scanner.next();
		for (byte i = 0; i < müşteriSayısı; i++) {
			if (ad[i].equalsIgnoreCase(adGiriş)) {
				müşteriBulundu = true;
				do {
					System.out.println("Şifrenizi giriniz.");
					if (şifreGiriş.equals(şifreGiriş)) {
						System.out.println("Hoşgeldiniz, " + ad[i]);
						müşteriNumarası = i;
						break;
					}
					System.out.println("Yanlış şifre.");
				} while (!şifreGiriş.equals(şifre[i]) || !şifreGiriş.equals("."));

			}
		}

		if (!müşteriBulundu && add(ad, "") == null) {
			if (EH("Adınıza bir hesap bulunamadı. Yeni bir hesap oluşturmak ister misiniz? (E/H)")) {
				System.out.println("Adınız nedir?");
				
			}
		} else {

		}

		System.out.println(
				"1: Bakiye sorgulama\n2: Para yatırma\n3: Para çekme\n4: Mevduat hesabı\n5: Şifre değiştirme\n6: Hesap silme");
		byte menu = scanner.nextByte();
		switch (menu) {
		case 1:

			break;
		case 2:

			break;
		case 3:

			break;
		case 4:

			break;

		}
		scanner.close();

	}

	public static String[] add(String[] array, String item) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] == null) { // null olan en küçük indekse veriyi gir.
				array[i] = item;
				return array;
			}
		}
		return null; // Array doluysa null döndür.
	}
	
	public static boolean EH(String ilk) {
		Scanner scanner = new Scanner(System.in);
		String input = ""; 
		System.out.println(ilk); // İlk prompt ile sor, hatalıysa döngüde sor.
		input = scanner.next().toLowerCase();
		while (!(input.equals("e") || input.equals("h"))) {
			System.out.println("Yanlış girdi. Yeniden deneyin. (E/H)");
			input = scanner.next().toLowerCase();
		}
		if (input.equals("e")) return true;
		return false;
	}

}
