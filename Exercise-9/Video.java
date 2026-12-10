
public class Video extends Icerik implements Indirilebilir, Paylasilabilir {
	 private String kanal;
	 // TODO: Parametreli constructor ve super(...) çağrısı.
	 public Video(String icerik, int sureDakika, String kanal) {
		 super(icerik, sureDakika);
		 this.kanal = kanal;
	 }
	 @Override
	 public void oynat() {
	 // TODO: Video oynatma mesajı yazdırınız.
		 System.out.println("Video oynatılıyor: "+super.baslik+" (Kanal:"+kanal+")");
	 }
	 @Override
	 public void indir() {
	 // TODO: Video indirme mesajı yazdırınız.
		 System.out.println("Video indirildi: "+baslik);
	 }
	 @Override
	 public void paylas() {
	 // TODO: Video paylaşma mesajı yazdırınız.
		 System.out.println("Video paylaşıldı: "+baslik);
	 }
}