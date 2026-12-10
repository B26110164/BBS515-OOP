
public class Sarki extends Icerik implements Indirilebilir {
	 private String sanatci;
	 // TODO: Parametreli constructor ve super(...) çağrısı.
	 
	 public Sarki(String baslik, int sureDakika, String sanatci) {
		 super(baslik, sureDakika);
		 this.sanatci = sanatci;
	 }
	 @Override
	 public void oynat() {
	 // TODO: Şarkı oynatma mesajı yazdırınız.
		 System.out.println("Şarkı oynatılıyor: "+super.baslik+" (Sanatçı:"+sanatci+")");
	 }
	 @Override
	 public void indir() {
	 // TODO: Şarkı indirme mesajı yazdırınız.
		 System.out.println("Şarkı indirildi: "+ super.baslik);
	 }
}
