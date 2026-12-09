package hafta12;

public class Func {
	public static void Görüntüle(String ad, int dk, int sms, int inter, double net) {
		System.out.printf(
				"İsim: %s\nDakika kullanımı: %d\nSMS kullanımı: %d\nİnternet kullanımı: %d\nFatura bedeli: %f\n\n",
				ad, dk, sms, inter, net);
	}
}
