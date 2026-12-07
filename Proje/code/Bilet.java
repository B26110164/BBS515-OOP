
public class Bilet {
	String biletSinifi;
	double ucret;
	String indirimTuru;
	double indirimOrani;
	double indirimliUcret;
	
	String tarih;
	String sefer;
	String saat;
	String binisIstasyonu;
	String inisIstasyonu;
	int vagon;
	String koltuk;
	
	public Bilet(String biletSinifi,String indirimTuru, String tarih, String sefer,String saat, String binisIstasyonu, String inisIstasyonu, int vagon, String koltuk) {
		this.biletSinifi = biletSinifi;
		switch (biletSinifi) {
			case "Ekonomi":
				this.ucret = 500;
				break;
			case "Business":
				this.ucret = 1000;
				break;
			case "Engelli":
				this.ucret = 400;
				break;
			default:
				this.ucret = -100;
		}
		this.indirimTuru = indirimTuru;
		switch (indirimTuru) {
			case "Standart":
				this.indirimOrani = 0;
				break;
			case "Engelli":
				this.indirimOrani = 65;
				break;
			case "65yaş":
				this.indirimOrani = 50;
				break;
			case "12yaş":
				this.indirimOrani = 45;
				break;
			case "TCDD":
				this.indirimOrani = 40;
				break;
			default:
				this.indirimOrani = 65;
				break;
		}
		this.indirimliUcret = this.ucret *(100-this.indirimOrani)/100;
		this.tarih = tarih;
		this.sefer = sefer;
		this.saat = saat;
		this.binisIstasyonu = binisIstasyonu;
		this.inisIstasyonu = inisIstasyonu;
		this.vagon = vagon;
		this.koltuk = koltuk;
	}
}
