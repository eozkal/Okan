package hafta12;

import java.util.Scanner;

public class FaturaHesapla {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Kaç kişi kabul edilsin?");
		int ks = scanner.nextInt();
		byte menu = 0;
		double gelirVergisi = 0.13, damgaVergisi = 0.004, dkKatsayı = 0.8, smsKatsayı = 0.65, interKatsayı = 15,
				faturaOrtalama = 0, enDüşükFatura;
		String ad[] = new String[ks];
		int dk[] = new int[ks];
		int sms[] = new int[ks];
		int inter[] = new int[ks];
		double net[] = new double[ks];
		String search = "";

		for (int i = 0; i < ks; i++) {
			System.out.println(i + 1 + ". kişinin ismi?");
			ad[i] = scanner.next();
			System.out.println(i + 1 + ". kişinin dakika kullanımı?");
			dk[i] = scanner.nextInt();
			System.out.println(i + 1 + ". kişinin SMS kullanımı?");
			sms[i] = scanner.nextInt();
			System.out.println(i + 1 + ". kişinin internet kullanımı?");
			inter[i] = scanner.nextInt();
			net[i] = (dk[i] * dkKatsayı + sms[i] * smsKatsayı + inter[i] * interKatsayı)
					* (1 + gelirVergisi + damgaVergisi);
		}

		do {
			System.out.println(
					"1: Listeleme\n2: İsim arama\n3: Düzeltme\n4: İsim - net fatura listesi\n5: Ortalamadan yüksek faturalar\n6: En düşük fatura\n7: Çıkış");
			menu = scanner.nextByte();

			switch (menu) {

			case 1:
				for (int i = 0; i < ks; i++) {
					Func.Görüntüle(ad[i], dk[i], sms[i], inter[i], net[i]);
				}
				break;

			case 2:
				System.out.println("Aranacak kişinin ismi?");
				search = scanner.next();
				for (int i = 0; i < ks; i++) {
					if (search.equalsIgnoreCase(ad[i])) {
						Func.Görüntüle(ad[i], dk[i], sms[i], inter[i], net[i]);
						break;
					}
					if (i == ks - 1) {
						System.out.println(search + " adlı kişi bulunamadı.");
					}
				}
				break;

			case 3:
				System.out.println("Düzeltilecek kişinin ismi?");
				search = scanner.next();
				for (int i = 0; i < ks; i++) {
					if (search.equalsIgnoreCase(ad[i])) {
						System.out.println(i + 1 + ". kişinin ismi?");
						ad[i] = scanner.next();
						System.out.println(i + 1 + ". kişinin dakika kullanımı?");
						dk[i] = scanner.nextInt();
						System.out.println(i + 1 + ". kişinin SMS kullanımı?");
						sms[i] = scanner.nextInt();
						System.out.println(i + 1 + ". kişinin internet kullanımı? (GB)");
						inter[i] = scanner.nextInt();
						net[i] = (dk[i] * dkKatsayı + sms[i] * smsKatsayı + inter[i] * interKatsayı)
								* (1 + gelirVergisi + damgaVergisi);
						break;
					}
					if (i == ks - 1) {
						System.out.println(search + " adlı kişi bulunamadı.");
					}
				}
				break;

			case 4:
				for (int i = 0; i < ks; i++) {
					System.out.printf("İsim: %s\nFatura bedeli: %f\n\n", ad[i], net[i]);
				}
				break;

			case 5:
				faturaOrtalama = 0;
				for (int i = 0; i < ks; i++) {
					faturaOrtalama += net[i];
				}
				faturaOrtalama /= ks;
				for (int i = 0; i < ks; i++) {
					if (net[i] > faturaOrtalama) {
						Func.Görüntüle(ad[i], dk[i], sms[i], inter[i], net[i]);
					}
				}
				break;

			case 6:
				enDüşükFatura = net[0];
				for (int i = 0; i < ks; i++) {
					if (net[i] < enDüşükFatura)
						enDüşükFatura = net[i];
				}
				for (int i = 0; i < ks; i++) {
					if (enDüşükFatura == net[i])
						Func.Görüntüle(ad[i], dk[i], sms[i], inter[i], net[i]);
				}
				break;

			case 7:
				scanner.close();
				System.exit(0);
				
			default:
				System.out.println("Yanlış girdi.");
			}

		} while (true);

	}

}
