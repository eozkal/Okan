package ekstra;

import java.util.Scanner;

public class Bank {

	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Kaç müşteri kabul edilsin? (menüler için çıkış = \".\")");
		byte müşteriSayısı = scanner.nextByte();
		boolean müşteriBulundu = false;
		String ad[] = new String[müşteriSayısı];
		String şifre[] = new String[müşteriSayısı];
		float bakiye[] = new float[müşteriSayısı];
		float mevduatBakiye[] = new float[müşteriSayısı];
		int müşteriNumarası = -1, transferMüşteriNumarası = -1, beklenenGün;
		String şifreGiriş = "", adGiriş = "", transferAdGiriş = "";
		float transferMiktarı = 0;
		byte menu;
		do {
			for (;;) {
				System.out.println("Adınız nedir?");
				adGiriş = scanner.next();
				if (adGiriş.equals("."))
					System.exit(0);
				for (byte i = 0; i < müşteriSayısı; i++) {
					if (ad[i] != null && ad[i].equalsIgnoreCase(adGiriş)) {
						müşteriBulundu = true;
						müşteriNumarası = i;
						do {
							System.out.println("Şifreniz nedir?");
							şifreGiriş = scanner.next();
							if (şifreGiriş.equals(".")) {
								müşteriBulundu = false;
								break;
							}
							if (şifreGiriş.equals(şifre[müşteriNumarası])) {
								System.out.println("Hoşgeldiniz, " + ad[i]);
								bekle();
								break;
							}
							System.out.println("Yanlış şifre.");
						} while (true);

					}
				}

				if (!müşteriBulundu && boşlukBul(ad) != -1 && !şifreGiriş.equals(".")) {
					if (evetHayır("Adınıza bir hesap bulunamadı. Yeni bir hesap oluşturmak ister misiniz? (E/H)")) {
						müşteriNumarası = boşlukBul(ad);
						ad[müşteriNumarası] = adGiriş;
						System.out.println("Şifreniz ne olsun?");
						şifreGiriş = scanner.next();
						şifre[müşteriNumarası] = şifreGiriş;
						System.out.println("Hoşgeldiniz, " + ad[müşteriNumarası]);
						bekle();
						bakiye[müşteriNumarası] = 0;
						mevduatBakiye[müşteriNumarası] = 0;
						müşteriBulundu = true;
					}
				} else if (!müşteriBulundu && boşlukBul(ad) == -1) {
					System.out.println("Adınıza hesap bulunamadı ve müşteri kapasitemiz dolu.");
					bekle();
				}

				if (müşteriBulundu)
					break;
				System.out.println("Yeniden deneyin.");
				bekle();
			}
			do {
				System.out.println(
						"1: Bakiye sorgulama\n2: Para yatırma\n3: Para çekme\n4: Mevduat hesabı\n5: Şifre değiştirme\n6: Hesap silme\n7: Transfer\n0: Çıkış");
				menu = scanner.nextByte();
				switch (menu) {
				case 1:
					System.out.println("Bakiyeniz: " + bakiye[müşteriNumarası]);
					bekle();
					break;
				case 2:
					bakiye[müşteriNumarası] = bakiyeHesap("Yatıracağınız para miktarı: ", bakiye[müşteriNumarası], 1);
					System.out.println("Yeni bakiyeniz: " + bakiye[müşteriNumarası]);
					bekle();
					break;
				case 3:
					bakiye[müşteriNumarası] = bakiyeHesap("Çekeceğiniz para miktarı: ", bakiye[müşteriNumarası], -1);
					System.out.println("Yeni bakiyeniz: " + bakiye[müşteriNumarası]);
					bekle();
					break;
				case 4:
					do {
						System.out.println("Yıllık faiz oranımız: %45\n" + "1: Mevduat hesaba para yatırma\n"
								+ "2: Mevduat hesaptan para çekme\n" + "3: Bekleme\n"
								+ "4: Mevduat bakiyeyi ana bakiyeye aktarma\n"
								+ "0: Ana menü\n");
						menu = scanner.nextByte();

						switch (menu) {

						case 1:
							mevduatBakiye[müşteriNumarası] = bakiyeHesap("Yatıracağınız para miktarı: ",
									mevduatBakiye[müşteriNumarası], 1);
							System.out.println("Yeni mevduat bakiyeniz: " + mevduatBakiye[müşteriNumarası]);
							bekle();
							break;

						case 2:
							mevduatBakiye[müşteriNumarası] = bakiyeHesap("Çekeceğiniz para miktarı: ",
									mevduatBakiye[müşteriNumarası], -1);
							System.out.println("Yeni mevduat bakiyeniz: " + mevduatBakiye[müşteriNumarası]);
							bekle();
							break;

						case 3:
							System.out.println("Kaç gün bekleyeceksiniz?");
							beklenenGün = scanner.nextInt();
							while (beklenenGün <= 0) {
								System.out.println("Gün sayısı negatif veya 0 olamaz.");
								beklenenGün = scanner.nextInt();
							}
							mevduatBakiye[müşteriNumarası] = (mevduatBakiye[müşteriNumarası] * 45 * beklenenGün)
									/ 36500;
							System.out.println("Yeni mevduat bakiyeniz: " + mevduatBakiye[müşteriNumarası]);
							bekle();
							break;

						case 4:
							bakiye[müşteriNumarası] += mevduatBakiye[müşteriNumarası];
							System.out.println("Paranız aktarıldı. Yeni bakiyeniz: " + bakiye[müşteriNumarası]);
							bekle();
							break;
						default:
							System.out.println("Yanlış girdi.");
							bekle();
							break;
						}

					} while (menu != 0);
					break;

				case 5:
					System.out.println("Mevcut şifreniz nedir?");
					şifreGiriş = scanner.next();
					while (!şifreGiriş.equals(şifre[müşteriNumarası]) || şifreGiriş == ".") {
						System.out.println("Yanlış şifre girdiniz. Tekrar deneyin.");
						şifreGiriş = scanner.next();
					}
					if (şifreGiriş != ".") {
						System.out.println("Yeni şifreniz ne olsun?");
						şifre[müşteriNumarası] = scanner.next();
					}
					break;
				case 6:
					System.out.println("Şifreniz nedir?");
					şifreGiriş = scanner.next();
					while (!şifreGiriş.equals(şifre[müşteriNumarası]) || şifreGiriş == ".") {
						System.out.println("Yanlış şifre girdiniz. Tekrar deneyin.");
						şifreGiriş = scanner.next();
					}
					if (şifreGiriş != "." && evetHayır("Hesabınızı silmek istediğinizden emin misiniz?")) {
						System.out.println("Hesabınız silinmiştir.");
						bekle();
						ad[müşteriNumarası] = null;
						şifre[müşteriNumarası] = null;
						bakiye[müşteriNumarası] = 0;
						mevduatBakiye[müşteriNumarası] = 0;
						müşteriBulundu = false;
						menu = 0;
					}
					break;
				case 7:
					do {
						System.out.println("Hangi kişiye transfer etmek istersiniz?");
						transferAdGiriş = scanner.next();
						if (transferAdGiriş.equals("."))
							break;
						transferMüşteriNumarası = stringBul(ad, transferAdGiriş);
						if (transferMüşteriNumarası == müşteriNumarası) {
							System.out.println("Kendinize transfer edemezsiniz.");
							bekle();
						} else if (transferMüşteriNumarası == -1) {
							System.out.println("\"" + transferAdGiriş + "\" adında bir hesap bulunamadı.");
							bekle();
						} else {
							do {
								System.out.println(
										transferAdGiriş + " adlı kişiye ne kadar para transfer etmek istersiniz?");
								transferMiktarı = scanner.nextFloat();
								if (transferMiktarı <= 0) {
									System.out.println("Miktar negatif veya 0 olamaz.");
									bekle();
								} else if (transferMiktarı > bakiye[müşteriNumarası]) {
									System.out.println("Yetersiz bakiye. En fazla " + bakiye[müşteriNumarası]
											+ " kadar transfer edebilirsiniz.");
									bekle();
								} else {
									bakiye[müşteriNumarası] -= transferMiktarı;
									bakiye[stringBul(ad, transferAdGiriş)] += transferMiktarı;
									System.out.println(transferAdGiriş + " adlı kişiye " + transferMiktarı
											+ " miktarında para transfer ettiniz.\nYeni bakiyeniz: "
											+ bakiye[müşteriNumarası]);
									bekle();
									break;
								}
							} while (true);
						}

						break;
					} while (true);
					break;
				case 0:
					müşteriBulundu = false;
					System.out.println(ad[müşteriNumarası] + " adlı hesaptan çıkış yapıldı.");
					break;
				}
			} while (menu != 0);
		} while (!adGiriş.equals("."));

	}

	public static int stringBul(String[] array, String string) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] != null && array[i].equals(string)) { // string olan en küçük indeksi döndür.
				return i;
			}
		}
		return -1; // Bulunamadıysa -1 döndür.
	}

	public static int boşlukBul(String[] array) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] == null) { // null olan en küçük endeksi döndür.
				return i;
			}
		}
		return -1; // Bulunamadıysa -1 döndür.
	}

	public static boolean evetHayır(String ilk) {
		String input = "";
		System.out.println(ilk); // İlk prompt ile sor, hatalıysa döngüde sor.
		input = scanner.next().toLowerCase();
		while (!(input.equals("e") || input.equals("h"))) {
			System.out.println("Yanlış girdi. Yeniden deneyin. (E/H)");
			input = scanner.next().toLowerCase();
		}
		if (input.equals("e"))
			return true;
		return false;
	}

	public static float bakiyeHesap(String prompt, float bakiye, int katsayı) {
		System.out.println(prompt);
		float giriş = scanner.nextFloat(), sonuç = bakiye + giriş * katsayı;
		while (giriş <= 0 && sonuç < 0) {
			if (giriş <= 0) {
				System.out.println("Miktar negatif veya 0 olamaz.");
				bekle();
			}
			if (sonuç < 0) {
				System.out.println("Yetersiz bakiye.");
				bekle();
			}
			giriş = scanner.nextFloat();
			sonuç = bakiye + giriş * katsayı;
		}
		return sonuç;
	}

	public static void bekle() {
		try { // sleep komutu gereği try-catch bloğunda tutulması gerekir.
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}