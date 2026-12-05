
public class SabitDegerler {
	public static String[] istasyonlar = {"Ankara", "Eryaman", "Polatlı", "Eskişehir", "Bozüyük", "Bilecik", "Arifiye", "İzmit", "Gebze", "Pendik", "Bostancı", "Söğütlüçeşme", "Bakırköy","Halkalı","Pamukova", "Selçuklu",
				"Konya","Çumra","Karaman", "Kayaş", "Elmadağ", "Kırıkkale", "Yerköy", "Yozgat", "Sorgun", "Akdağmadeni", "Yıldızeli", "Sivas"};
	public static String[] hatlar = {"Ankara-İstanbul","İstanbul-Ankara", "Ankara-Eskişehir","Eskişehir-Ankara", "İstanbul-Konya","Konya-İstanbul", "Ankara-Karaman","Karaman-Ankara", "Ankara-Sivas","Sivas-Ankara"};
	
	static Istasyon[] istasyonDizi = new Istasyon[istasyonlar.length];
	
	static Guzergah[] guzergahDizi = new Guzergah[10];
	
	static String[] saatler = {"06:45", "08:00", "10:30", "12:00", "14:30", "17:00", "18:45"};
	
	static Sefer[] seferDizi = new Sefer[saatler.length*guzergahDizi.length];
	
	public static void istasyonlariOlustur() {
		
		Guzergah g1 = new Guzergah(hatlar[0],1);
		Guzergah g2 = new Guzergah(hatlar[1],-1);
		Guzergah g3 = new Guzergah(hatlar[2],1);
		Guzergah g4 = new Guzergah(hatlar[3],-1);
		Guzergah g5 = new Guzergah(hatlar[4],-1);
		Guzergah g6 = new Guzergah(hatlar[5],1);
		Guzergah g7 = new Guzergah(hatlar[6],-1);
		Guzergah g8 = new Guzergah(hatlar[7],1);
		Guzergah g9 = new Guzergah(hatlar[8],-1);
		Guzergah g10 = new Guzergah(hatlar[9],1);
		
		//Ankara
		
		Guzergah[] guzergahlar = new Guzergah[8];
		guzergahlar[0] = g1;
		guzergahlar[1] =g2;
		guzergahlar[2] = g3;
		guzergahlar[3] =g4;
		guzergahlar[4] = g7;
		guzergahlar[5] =g8;
		guzergahlar[6] = g9;
		guzergahlar[7] =g10;
		
		Istasyon istasyon = new Istasyon(istasyonlar[0],guzergahlar,0);
		istasyonDizi = new Istasyon[istasyonlar.length];
		istasyonDizi[0] = istasyon;
		
		//Ankara-İstanbul & Ankara-Eskişehir
		guzergahlar = null;
		guzergahlar = new Guzergah[4];
		guzergahlar[0] = g1;
		guzergahlar[1] =g2;
		guzergahlar[2] = g3;
		guzergahlar[3] = g4;
		
		
		for (int i =1; i<=2; i++) {
			istasyon = new Istasyon(istasyonlar[i],guzergahlar,i);
			istasyonDizi[i] = istasyon;
		}
		
		//Ankara-İstanbul & Ankara-Eskişehir & İstanbul-Konya
		guzergahlar = null;
		guzergahlar = new Guzergah[6];
		guzergahlar[0] = g1;
		guzergahlar[1] =g2;
		guzergahlar[2] = g3;
		guzergahlar[3] = g4;
		guzergahlar[4] =g5;
		guzergahlar[5] = g6;
		
		
		istasyon = new Istasyon(istasyonlar[3],guzergahlar,3);
		istasyonDizi[3] = istasyon;
		
		//Ankara-İstanbul & İstanbul-Konya
		guzergahlar = null;
		guzergahlar = new Guzergah[4];
		guzergahlar[0]= g1;
		guzergahlar[1]= g2;
		guzergahlar[2]= g5;
		guzergahlar[3]= g6;
		
		
		for (int i = 4; i<=13; i++) {
			istasyon = new Istasyon(istasyonlar[i],guzergahlar,i);
			istasyonDizi[i] = istasyon;
		}
		//İstanbul-Konya & Ankara-Karaman
		guzergahlar = null;
		guzergahlar = new Guzergah[4];
		guzergahlar[0] = g5;
		guzergahlar[1] = g6;
		guzergahlar[2] = g7;
		guzergahlar[3] = g8;

		istasyon = new Istasyon(istasyonlar[14],guzergahlar,5.5);
		istasyonDizi[14] = istasyon;
		
		istasyon = new Istasyon(istasyonlar[15],guzergahlar,-1);
		istasyonDizi[15] = istasyon;
		
		istasyon = new Istasyon(istasyonlar[16],guzergahlar,-2);
		istasyonDizi[16] = istasyon;
		
		//Ankara-Karaman
		guzergahlar = null;
		guzergahlar = new Guzergah[2];
		guzergahlar[0] = g7;
		guzergahlar[1] = g8;
		
		istasyon = new Istasyon(istasyonlar[17],guzergahlar,-3);
		istasyonDizi[17] = istasyon;
		
		istasyon = new Istasyon(istasyonlar[18],guzergahlar,-4);
		istasyonDizi[18] = istasyon;
		
		//Ankara-Sivas
		guzergahlar = null;
		guzergahlar = new Guzergah[2];
		guzergahlar[0] = g9;
		guzergahlar[1] = g10;
		for (int i=19; i<istasyonlar.length; i++) {
			istasyon = new Istasyon(istasyonlar[i],guzergahlar,14-i);
			istasyonDizi[i] = istasyon;
		}
	}
	public static void istasyonlariYazdir() {
		for (Istasyon i : istasyonDizi ) {
			System.out.println(i.ad);
		}
	}
	public static void guzergahlariOlustur() {
		
		Istasyon nereden = istasyonDizi[0];
		Istasyon nereye = istasyonDizi[13]; 
		
		guzergahDizi[0] = new Guzergah("Ankara-İstanbul",nereden, nereye,1);
		guzergahDizi[1] = new Guzergah("İstanbul-Ankara", nereye, nereden,-1);
		
		nereye = istasyonDizi[3];
		
		guzergahDizi[2] = new Guzergah("Ankara-Eskişehir", nereden, nereye,1);
		guzergahDizi[3] = new Guzergah("Eskişehir-Ankara", nereye, nereden,-1);
		
		nereden = istasyonDizi[13];
		nereye = istasyonDizi[16];
		
		guzergahDizi[4] = new Guzergah("İstanbul-Konya", nereden, nereye,-1);
		guzergahDizi[5] = new Guzergah("Konya-İstanbul", nereye, nereden,1);
		
		nereden = istasyonDizi[0];
		nereye = istasyonDizi[18];
		
		guzergahDizi[6] = new Guzergah("Ankara-Karaman",nereden, nereye,-1);
		guzergahDizi[7] = new Guzergah("Karaman-Ankara",nereye, nereden,1);
		
		nereye = istasyonDizi[istasyonlar.length-1];
		
		guzergahDizi[8] = new Guzergah("Ankara-Sivas", nereden, nereye,-1);
		guzergahDizi[9] = new Guzergah("Sivas-Ankara", nereye, nereden,1);
		
	}
	public static void guzergahlariYazdir() {
		for (Guzergah i : guzergahDizi ) {
			System.out.println(i.ad);
		}
	}
	
	public static void seferleriOlustur() {
		int t = 0;
		for (Guzergah g:guzergahDizi) {
			for (int i = 0; i<saatler.length;i++) {
				Sefer sefer = new Sefer(g.ad,g.nereden,g.nereye,g.yon,saatler[i]);
				seferDizi[t*saatler.length+i] = sefer;
			}
			t++;
		}

	}
	public static void seferleriYazdir() {
		for (Sefer s : seferDizi ) {
			System.out.println(s.ad +" "+ s.saat);
		}
		
	}
}
