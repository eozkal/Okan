package ekstra;

import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Kaç müşteri kabul edilsin? (menüler için çıkış = \".\"");
		byte müşteriSayısı = scanner.nextByte();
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

		if (dolu(ad)) {
			System.out.println("Adınıza bir hesap bulunamadı. Yeni bir hesap oluşturmak ister misiniz?");
			if (scanner.next().equalsIgnoreCase("E")) {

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

	public static boolean dolu(Object[] array) { // Bu metot için sadece f'in float veya null tipli olmasının nasıl ele alınması gerektiği AI ile araştırılmıştır.
		for (Object f : array) {
			if (f == null) return false;
		}
		return true;
	}

}
