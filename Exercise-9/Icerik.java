
public abstract class Icerik {
	protected String baslik;
	protected int sureDakika;
	
	// TODO: Parametreli constructor yazınız.
	public Icerik(String baslik, int sureDakika) {
		this.baslik = baslik;
		this.sureDakika = sureDakika;
	}
	public abstract void oynat();
	public void bilgileriYazdir() {
		// TODO: Başlık ve süreyi yazdırınız.
		System.out.println("Baslik: "+baslik);
		System.out.println("Süre: "+ sureDakika+" dk");
	 }

}
