
public class Guzergah {
	String ad;
	Istasyon nereden;
	Istasyon nereye;
	double yon;
	
	public Guzergah() {
		
	}
	
	public Guzergah(String ad, double yon) {
		this.ad = ad;
		this.yon = yon;
	}
	
	public Guzergah(String ad, Istasyon nereden, Istasyon nereye, double yon) {
		this.ad = ad;
		this.nereden = nereden;
		this.nereye = nereye;
		this.yon = yon;
	}
}
