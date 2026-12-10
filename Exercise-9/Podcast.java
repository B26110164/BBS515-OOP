
public class Podcast extends Icerik implements Paylasilabilir {
	 private String sunucu;
	 // TODO: Parametreli constructor ve super(...) çağrısı.
	 public Podcast(String baslik, int sureDakika, String sunucu) {
		 super(baslik, sureDakika);
		 this.sunucu = sunucu;
	 }
	 @Override
	 public void oynat() {
	 // TODO: Podcast oynatma mesajı yazdırınız.
		 System.out.println(String.format("Podcast oynatılıyor: %s (Sunucu: %s)", super.baslik, sunucu));
	 }
	 @Override
	 public void paylas() {
	 // TODO: Podcast paylaşma mesajı yazdırınız.
		 System.out.println("Podcast paylaşıldı: "+super.baslik);
	 }
}
