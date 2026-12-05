
public class Sefer extends Guzergah{
	String saat;
	
	public Sefer()
	{
		
	}
	public Sefer(String ad, Istasyon nereden, Istasyon nereye, double yon, String saat) {
		super(ad,nereden,nereye,yon);
		this.saat = saat;
	}
}
