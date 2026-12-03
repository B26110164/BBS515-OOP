
public class Gonderi {
	String takipNo;
	double agirlik;
	
	public Gonderi(String takipNo, double agirlik) {
		this.takipNo = takipNo;
		this.agirlik = agirlik;
	}
	public void gonder() {
		System.out.println("Gonderi hazirlaniyor.");
	}
	public void bilgileriYazdir() {
		System.out.println("Takip No: "+takipNo);
		System.out.println("Ağırlık :" +agirlik);
	}
}
