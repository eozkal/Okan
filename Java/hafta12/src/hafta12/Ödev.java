package hafta12;

import java.util.Scanner;

public class Ödev {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Kaç kişi analiz edilsin?");
		int ks = scanner.nextInt(), bul = -1;
		String ad[] = new String[ks];
		int maaş[] = new int[ks];
		int pazar[] = new int[ks];
		int market[] = new int[ks];
		int bakiye[] = new int[ks];
		double maaşTop = 0, pazarTop = 0, marketTop = 0, bakiyeTop = 0;
		String arama = "";
		byte menü = 0;

		for (int i = 0; i < ks; i++) {
			System.out.println(i + 1 + ". kişinin adı?");
			ad[i] = scanner.next();
			System.out.println(i + 1 + ". kişinin aylık maaşı?");
			maaş[i] = scanner.nextInt();
			System.out.println(i + 1 + ". kişinin haftalık pazar harcamaları?");
			pazar[i] = scanner.nextInt();
			System.out.println(i + 1 + ". kişinin aylık market harcamaları?");
			market[i] = scanner.nextInt();
			bakiye[i] = maaş[i] - pazar[i] * 4 - market[i];
		}

		do {
			System.out.println(
					"1: Listeleme\n2: İsim arama\n3: Ortalamalar\n4: İsim - bakiye\n5: En yüksek market harcaması\n6: Çıkış");
			menü = scanner.nextByte();
			switch (menü) {
			case 1:
				for (int i = 0; i < ks; i++) {
					liste(ad[i], maaş[i], pazar[i], market[i], bakiye[i]);
				}
				break;
			case 2:
				System.out.println("Aranacak kişinin ismi?");
				arama = scanner.next();
				bul = ara(ad, arama);
				if (bul != -1) {
					liste(ad[bul], maaş[bul], pazar[bul], market[bul], bakiye[bul]);
				} else
					System.out.println(arama + " adlı kişi bulunamadı.");
				break;
			case 3:
				maaşTop = 0;
				pazarTop = 0;
				marketTop = 0;
				bakiyeTop = 0;
				for (int i = 0; i < ks; i++) {
					maaşTop += maaş[i];
					pazarTop += pazar[i];
					marketTop += market[i];
					bakiyeTop += bakiye[i];
				}
				System.out.printf(
						"Maaş ortalaması: %f\nHaftalık pazar harcama ortalaması: %f\nAylık market harcama ortalaması: %f\nBakiye ortalaması: %f\n\n",
						maaşTop / ks, pazarTop / ks, marketTop / ks, bakiyeTop / ks);
				break;
			case 4:
				System.out.println("Aranacak kişinin ismi?");
				arama = scanner.next();
				bul = ara(ad, arama);
				System.out.printf("İsim: %s\nBakiye: %d\n\n", ad[bul], bakiye[bul]);
				break;
			case 5:
				marketTop = 0;
				for (int i = 0; i < ks; i++) {
					if (market[i] > marketTop)
						marketTop = market[i];
				}
				bul = ara(market, marketTop);
				liste(ad[bul], maaş[bul], pazar[bul], market[bul], bakiye[bul]);
				break;
			case 6:
				scanner.close();
				System.exit(0);
			}
		} while (true);
	}

	public static void liste(String ad, int maaş, int pazar, int market, int bakiye) {
		System.out.printf(
				"İsim: %s\nMaaş: %d\nHaftalık pazar harcaması: %d\nAylık market harcaması: %d\nBakiye: %d\n\n", ad,
				maaş, pazar, market, bakiye);
	}

	public static int ara(String array[], String arama) {
		for (int i = 0; i < array.length; i++)
			if (arama.equalsIgnoreCase(array[i]))
				return i;
		return -1;
	}
	
	public static int ara(int array[], double arama) {
		for (int i = 0; i < array.length; i++)
			if (arama == array[i])
				return i;
		return -1;
	}

}
