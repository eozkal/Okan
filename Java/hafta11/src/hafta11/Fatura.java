package hafta11;

import java.util.Scanner;

public class Fatura {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Kişi sayısı: ");
		byte ks = scanner.nextByte(), find = 0;
		String adlar[] = new String[ks], search = "";
		int mt = 0, kt = 0, et = 0, st = 0, ft = 0, nett = 0, nettop = 0;;
		int maas[] = new int[ks];
		int kira[] = new int[ks];
		int elektrik[] = new int[ks];
		int su[] = new int[ks];
		int fatura[] = new int[ks];
		int net[] = new int[ks];
		byte menu, baltop = 0;

		for (int i = 0; i < ks; i++) {
			System.out.println(i + 1 + ". kişinin adı: ");
			adlar[i] = scanner.next();
			System.out.println(i + 1 + ". kişinin maaşı: ");
			maas[i] = scanner.nextInt();
			System.out.println(i + 1 + ". kişinin kirası: ");
			kira[i] = scanner.nextInt();
			System.out.println(i + 1 + ". kişinin elektrik faturası: ");
			elektrik[i] = scanner.nextInt();
			System.out.println(i + 1 + ". su faturası: ");
			su[i] = scanner.nextInt();
			System.out.println(i + 1 + ". ekstra faturası: ");
			fatura[i] = scanner.nextInt();
			net[i] = maas[i] - (kira[i] + elektrik[i] + su[i] + fatura[i]);
		}

		for (;;) {
			System.out.println(
					"1: Kişi arama\n2: Bütün kişiler\n3: Maaş ortalamaları\n4: Borçlu kişiler\n5: En yüksek bakiyeye sahip kişi\n6: Veri düzenleme\n0: Çıkış\n\n");
			menu = scanner.nextByte();
			switch (menu) {
			
			case 1: // Kişi arama
				System.out.println("Kişinin ismi: ");
				search = scanner.next();
				for (int i = 0; i < ks; i++) {
					if (adlar[i].equalsIgnoreCase(search)) {
						System.out.printf(
								"İsim: %s\nMaaşı: %d\nKirası: %d\nElektrik faturası: %d\nSu faturası: %d\nEkstra faturası: %d\nBakiyesi: %d\n\n",
								adlar[i], maas[i], kira[i], elektrik[i], su[i], fatura[i], net[i]);
						break;
					}
				}
				break;
				
			case 2: // Veri listeleme
				for (int i = 0; i < ks; i++) {
					System.out.printf(
							"İsim: %s\nMaaşı: %d\nKirası: %d\nElektrik faturası: %d\nSu faturası: %d\nEkstra faturası: %d\nBakiyesi: %d\n\n",
							adlar[i], maas[i], kira[i], elektrik[i], su[i], fatura[i], net[i]);
				}
				break;
				
			case 3: // Ortalamalar
				for (int i = 0; i < ks; i++) {
					mt += maas[i];
					kt += kira[i];
					st += su[i];
					et += elektrik[i];
					ft += fatura[i];
					nett += net[i];
				}
				System.out.printf(
						"Maaş ortalaması: %d\nKira ortalaması: %d\nElektrik faturası ortalaması: %d\nSu faturası ortalaması: %d\nEkstra faturası ortalaması: %d\nBakiye ortalaması: %d\n\n",
						mt / ks, kt / ks, et / ks, st / ks, ft / ks, nett / ks);
				break;
				
			case 4: // Borçlu olanlar
				for (int i = 0; i < ks; i++) {
					nett += net[i];
				}

				for (int i = 0; i < ks; i++) {
					if (net[i] < 0)
						System.out.printf(
								"İsim: %s\nMaaşı: %d\nKirası: %d\nElektrik faturası: %d\nSu faturası: %d\nEkstra faturası: %d\nBakiyesi: %d\n\n",
								adlar[i], maas[i], kira[i], elektrik[i], su[i], fatura[i], net[i]);
				}
				break;

			case 5: // En yüksek kalan
				baltop = 0;
				nettop = 0;
				for (byte i = 0; i < ks; i++) {
					if (net[i] > nettop) {
						nettop = net[i];
						baltop = i;
					}
				}
				System.out.printf(
						"İsim: %s\nMaaşı: %d\nKirası: %d\nElektrik faturası: %d\nSu faturası: %d\nEkstra faturası: %d\nBakiyesi: %d\n\n",
						adlar[baltop], maas[baltop], kira[baltop], elektrik[baltop], su[baltop], fatura[baltop],
						net[baltop]);
			    break;

			case 6: // Veri düzenleme
				System.out.println("Kişinin ismi: ");
				search = scanner.next();
				for (byte i = 0; i < ks; i++) {
					if (adlar[i].equalsIgnoreCase(search)) {
						find = i;
					}
				}
				System.out.println(find + 1 + ". kişinin yeni ismi: ");
				adlar[find] = scanner.next();
				System.out.println(find + 1 + ". kişinin maaşı: ");
				maas[find] = scanner.nextInt();
				System.out.println(find + 1 + ". kişinin kirası: ");
				kira[find] = scanner.nextInt();
				System.out.println(find + 1 + ". kişinin elektrik faturası: ");
				elektrik[find] = scanner.nextInt();
				System.out.println(find + 1 + ". su faturası: ");
				su[find] = scanner.nextInt();
				System.out.println(find + 1 + ". ekstra faturası: ");
				fatura[find] = scanner.nextInt();
				net[find] = maas[find] - (kira[find] + elektrik[find] + su[find] + fatura[find]);
				break;
				
			case 0: // Çıkış
				scanner.close();
				System.exit(0);

			default:
				System.out.println("Yanlış menü değeri.");
				break;
			}

		}

	}

}
