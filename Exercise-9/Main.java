
public class Main {

	public static void main(String[] args) {
		// TODO 1: s1, v1 ve p1 nesnelerini oluşturunuz.
		Sarki s1 = new Sarki("Gecenin Sesi", 4, "Deniz");
		Video v1 = new Video("Java Temelleri", 12, "EgitimTV");
		Podcast p1 = new Podcast("Yazilim Sohbetleri", 35, "Ayse");
		
		// TODO 2: Icerik[] icerikler dizisine ekleyiniz.
		Icerik[] icerikler = new Icerik[] {s1,v1,p1};
		
		// TODO 3: Indirilebilir[] indirilecekler dizisini kurunuz.
		Indirilebilir[] indirilecekler  = new Indirilebilir[] {s1,v1};
		
		// TODO 4: Paylasilabilir[] paylasilacaklar dizisini kurunuz.
		Paylasilabilir[] paylasilacaklar = new Paylasilabilir[] {v1,p1};
		
		// TODO 5: Normal for ile içerikleri oynatınız.
		System.out.println("---OYNATMA---");
		for (int i=0;i<icerikler.length; i++) {
			icerikler[i].bilgileriYazdir();
			icerikler[i].oynat();
		}
		// TODO 6: Normal for ile içerikleri indiriniz.
		System.out.println("---İNDİRME---");
		for (int i=0;i<indirilecekler.length; i++) {
			indirilecekler[i].indir();
		}
		// TODO 7: Normal for ile içerikleri paylaşınız.
		System.out.println("---PAYLAŞMA---");
		for (int i=0;i<paylasilacaklar.length; i++) {
			paylasilacaklar[i].paylas();
		}
	}

}
