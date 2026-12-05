
public class Tren {
	Vagon v1 = new Vagon("1");
	Vagon v2 = new Vagon("2");
	Vagon v3 = new Vagon("3");
	Vagon v4 = new Vagon("4");
	Vagon v5 = new Vagon("5");
	
	public int bosKoltukSay(Vagon v) {
		int bosSay = 0;
		for (Koltuk k:v.koltuklar) {
			if(k.durum.equals("Boş")) {
				bosSay++;
			}
		}
		return bosSay;
	}
}
