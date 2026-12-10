import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.io.File;

import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Main {

	public static void main(String[] args) {
		
		// İstasyonları oluştur
		SabitDegerler.istasyonlariOlustur();
		
		//SabitDegerler.istasyonlariYazdir();
		
		SabitDegerler.guzergahlariOlustur();
		
		//SabitDegerler.guzergahlariYazdir();
		
		SabitDegerler.seferleriOlustur();
		
		//SabitDegerler.seferleriYazdir();
		
		girisMenusunuGoster();
		odemeMenusunuGoster();
	}

	private static void odemeMenusunuGoster() {
		System.out.println("--------------------------------------------");
		System.out.println("--------------#Ödeme Menüsü#----------------");
		System.out.println("--------------------------------------------");
		System.out.println("Kredi kartı bilgilerini giriniz:");
		System.out.println("Kredi kartı sahibinin adı soyadı:");
		Scanner scanner = new Scanner(System.in);
		String kartSahibi = scanner.nextLine();
		Path pathKK = Path.of("TCDD_odeme.txt");
		String eklenecekMetin = kartSahibi;
		try {
			Files.writeString(pathKK, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		System.out.println("16 rakamdan oluşan kredi kartı:");
		scanner = new Scanner(System.in);
		long kkNo = scanner.nextLong();
		eklenecekMetin = System.lineSeparator()+Long.toString(kkNo);
		try {
			Files.writeString(pathKK, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		System.out.println("Son kullanma tarihi (AAYY):");
		scanner = new Scanner(System.in);
		int skt = scanner.nextInt();
		eklenecekMetin = System.lineSeparator()+Integer.toString(skt);
		try {
			Files.writeString(pathKK, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("CCV2:");
		scanner = new Scanner(System.in);
		int ccv2 = scanner.nextInt();
		eklenecekMetin = System.lineSeparator()+Integer.toString(ccv2);
		try {
			Files.writeString(pathKK, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
			Path path = Path.of("TCDD_bilet.txt");
			String icerik = Files.readString(path, StandardCharsets.UTF_8);
			String[] satirlar = icerik.split(System.lineSeparator());
			double toplamTutar = 0.0;
			for (String satir:satirlar) {
				System.out.println(satir);
				if(satir.contains("."))
					toplamTutar += Double.parseDouble(satir);
			}
			System.out.println("--------------------------------");
			System.out.println("Toplam Tutar: " + toplamTutar+" TL");
			System.out.println("--------------------------------");
			System.out.println("Bilet bilgilerini onaylıyor musunuz?(E/H)");
			scanner = new Scanner(System.in);
			String biletOnay = scanner.nextLine();
			if (biletOnay.equals("E") || biletOnay.equals("e")) {
				System.out.println("Biletiniz onaylanmıştır. Çıkış için \"Ç\"\'ye basınız.");
				System.out.println("Ana menü için herhangi bir tuşa basınız.");
				scanner = new Scanner(System.in);
				String cikisKomutu = scanner.next();
				if(cikisKomutu.equals("Ç") || cikisKomutu.equals("ç")) {
					return;
				}
				else {
					anaMenuyuGoster();
				}
			}else {
				System.out.println("Biletiniz oluşturulmadı.");
				System.out.println("Ana menüye yönlendiriliyorsunuz.");
				System.out.println("--------------------------------");
				anaMenuyuGoster();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private static void girisMenusunuGoster() {
		Path path = Path.of("TCDD_bilet.txt");
		String eklenecekMetin = "";
		System.out.println("Lütfen kullanıcı adını giriniz:");
		//System.out.println("Misafir olarak devam etmek için \"misafir\" yazınız:");
		//System.out.println("Yeni kullanıcı oluşturmak için \"yeni\" yazınız:");
		Scanner scanner = new Scanner(System.in);
		String kullaniciAdi = scanner.nextLine();
		if(kullaniciAdi!="misafir" && kullaniciAdi!="yeni") {
			System.out.println("Şifrenizi giriniz:");
			scanner = new Scanner(System.in);
			String sifre = scanner.nextLine();
			if(kullaniciAdi.equals("user") && sifre.equals("1234")) {
				
				
				byte yolcuSayisi = anaMenuyuGoster();
				Tren tren = null;
				tren = vagonMenusunuGoster(tren);
				int vagonNo = scanner.nextInt();
				
				
				eklenecekMetin = System.lineSeparator() + "Vagon:"+ vagonNo;
				try {
					Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				Vagon vagon = null;
				vagon = koltukMenusunuGoster(vagon);
				Koltuk[] koltukDizi = new Koltuk[yolcuSayisi];
				for(int i=0; i<yolcuSayisi; i++) {
					System.out.println("Koltuk seçiniz: ");
					scanner = new Scanner(System.in);
					String koltukNo = scanner.nextLine();
					
					for (Koltuk k:vagon.koltuklar) {
						if(k.ad.equals(koltukNo) && !k.durum.equals("Boş")) {
							System.out.println("Dolu bir koltuk seçtiniz, lütfen tekrar koltuk seçiniz!");
							System.out.println("Koltuk seçiniz: ");
							scanner = new Scanner(System.in);
							koltukNo = scanner.nextLine();
						}
							
					}
					
					eklenecekMetin = System.lineSeparator() + "Koltuk:"+ koltukNo;
					try {
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					System.out.println("Yolcunun cinsiyeti? ");
					scanner = new Scanner(System.in);
					String cinsiyet = scanner.nextLine();
					Koltuk koltuk = new Koltuk(koltukNo,cinsiyet);
					koltukDizi[i]= koltuk;
					System.out.println("---------------------------");
				}
				vagon.koltuklariDoldur(koltukDizi);
				vagon = koltukMenusunuGoster(vagon);
				
				Yolcu[] yolcuDizi = new Yolcu[yolcuSayisi];
				for (int i=0; i<yolcuSayisi; i++) {
					System.out.println((i+1)+". Yolcu Adı Soyadı:");
					scanner = new Scanner(System.in);
					String adSoyad = scanner.nextLine();
					eklenecekMetin = System.lineSeparator() + adSoyad;
					try {
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					System.out.println((i+1)+". Yolcu TCK No:");
					scanner = new Scanner(System.in);
					long tCkNo = scanner.nextLong();
					long tckKontrol = 10000000000L;
					if(tCkNo%2!=0 || tCkNo/tckKontrol<1 || tCkNo/(tckKontrol*10)>1) {
						System.out.println("Lütfen geçerli bir TC no girin:");
						scanner = new Scanner(System.in);
						tCkNo = scanner.nextLong();
					}
					eklenecekMetin = System.lineSeparator() + tCkNo;
					try {
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					System.out.println((i+1)+". Yolcu yaşı:");
					scanner = new Scanner(System.in);
					int yas = scanner.nextInt();
					eklenecekMetin = System.lineSeparator() + yas;
					try {
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					Yolcu yolcu = new Yolcu(adSoyad,tCkNo,yas);
					yolcuDizi[i] = yolcu;
					System.out.println("---------------------------");
					biletSinifiMenusunuGoster();
					System.out.println("Bilet Sınıfı seçiniz:");
					scanner = new Scanner(System.in);
					int biletSinifi = scanner.nextInt();
					String biletSinifiStr ="";
					switch(biletSinifi) {
						case 1:
							biletSinifiStr = "Ekonomi";
							break;
						case 2:
							biletSinifiStr = "Business";
							break;
						case 3:
							biletSinifiStr = "Engelli";
							break;
						default:
							biletSinifiStr = "";
							break;
					}
					eklenecekMetin = System.lineSeparator() + biletSinifiStr;
					try {
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					indirimTuruMenusunuGoster();	
					System.out.println("İndirim türünü seçiniz:");
					scanner = new Scanner(System.in);
					int indirimNo = scanner.nextInt();
					String indirimTuruStr ="";
					int indirimOrani = 0;
					switch(indirimNo) {
						case 1:
							indirimTuruStr = "Standart";
							indirimOrani = 0;
							break;
						case 2:
							indirimTuruStr = "Engelli";
							indirimOrani = 65;
							break;
						case 3:
							indirimTuruStr = "65yaş";
							indirimOrani = 50;
							break;
						case 4:
							indirimTuruStr = "12yaş";
							indirimOrani = 45;
							break;
						case 5:
							indirimTuruStr = "TCDD";
							indirimOrani = 40;
							break;
						default:
							indirimTuruStr = "";
							indirimOrani = 0;
							break;
					}
					eklenecekMetin = System.lineSeparator() + indirimTuruStr + System.lineSeparator()+ indirimOrani;
					try {
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					
					String tarih = "", seferAd="", seferSaat="";
					try {
						 String icerik = Files.readString(path, StandardCharsets.UTF_8);
						 String[] satirlar = icerik.split(System.lineSeparator());
						 String koltukStr = satirlar[7+i].substring(satirlar[7+i].length()-3).substring(0, 1).equals(":")?satirlar[7+i].substring(satirlar[7+i].length()-2):satirlar[7+i].substring(satirlar[7+i].length()-3);
						 Bilet bilet = new Bilet(satirlar[satirlar.length-3],satirlar[satirlar.length-2],satirlar[2],satirlar[4],satirlar[5],satirlar[0],satirlar[1],Integer.parseInt(satirlar[6].substring(6,7)),koltukStr);
						 yolcu.bilet = bilet;
						 System.out.println(yolcu.bilet.binisIstasyonu);
						 System.out.println(yolcu.bilet.inisIstasyonu);
						 System.out.println(yolcu.bilet.sefer);
						 System.out.println(yolcu.bilet.tarih);
						 System.out.println(yolcu.bilet.saat);
						 System.out.println(yolcu.bilet.vagon);
						 System.out.println(yolcu.bilet.koltuk);
						 
						 System.out.println(yolcu.adSoyad);
						 System.out.println(yolcu.TCKNo);
						 System.out.println(yolcu.yas);
						 System.out.println(yolcu.bilet.biletSinifi);
						 System.out.println(yolcu.bilet.indirimTuru);
						 System.out.println("%"+yolcu.bilet.indirimOrani);
						 System.out.println(bilet.indirimliUcret);
						 
						 eklenecekMetin = System.lineSeparator() + Double.toString(yolcu.bilet.indirimliUcret) ;
						 Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					}
					catch (IOException e) {
						System.out.println("Dosya okuma hatası!");
						e.printStackTrace();
					}
					
				}
				
			}
			else {
				System.out.println("Kullanıcı adı veya şifre hatalı!");
				girisMenusunuGoster();
			}
		}
		//scanner.close();
	}



	private static void indirimTuruMenusunuGoster() {
		System.out.println("-------------------------------------------------");
		System.out.println("---------------# İndirim Türü #------------------");
		System.out.println("1-) Standart - %0");
		System.out.println("2-) Engelli  - %65");
		System.out.println("3-) 65 yaş üstü - %50");
		System.out.println("4-) 12 yaş altı - %45");
		System.out.println("5-) TCDD personeli - %40");
		System.out.println("-------------------------------------------------");		
		
	}

	private static void biletSinifiMenusunuGoster() {
		System.out.println("-------------------------------------------------");
		System.out.println("---------------# Bilet Sınıfı #------------------");
		System.out.println("1-) Ekonomi");
		System.out.println("2-) Business");
		System.out.println("3-) Engelli");
		System.out.println("-------------------------------------------------");
	}

	private static Vagon koltukMenusunuGoster(Vagon vagon) {
		if (vagon==null)
			vagon = new Vagon();
		System.out.println("-------------------------------------------------");
		System.out.println("---------A--------B---------------C-------D-----");
		System.out.println("1\t"+vagon.k1a.durum+"\t"+vagon.k1b.durum+"\t\t"+vagon.k1c.durum+"\t"+vagon.k1d.durum);
		System.out.println("2\t"+vagon.k2a.durum+"\t"+vagon.k2b.durum+"\t\t"+vagon.k2c.durum+"\t"+vagon.k2d.durum);
		System.out.println("3\t"+vagon.k3a.durum+"\t"+vagon.k3b.durum+"\t\t"+vagon.k3c.durum+"\t"+vagon.k3d.durum);
		System.out.println("4\t"+vagon.k4a.durum+"\t"+vagon.k4b.durum+"\t\t"+vagon.k4c.durum+"\t"+vagon.k4d.durum);
		System.out.println("5\t"+vagon.k5a.durum+"\t"+vagon.k5b.durum+"\t\t"+vagon.k5c.durum+"\t"+vagon.k5d.durum);
		System.out.println("6\t"+vagon.k6a.durum+"\t"+vagon.k6b.durum+"\t\t"+vagon.k6c.durum+"\t"+vagon.k6d.durum);
		System.out.println("7\t"+vagon.k7a.durum+"\t"+vagon.k7b.durum+"\t\t"+vagon.k7c.durum+"\t"+vagon.k7d.durum);
		System.out.println("8\t"+vagon.k8a.durum+"\t"+vagon.k8b.durum+"\t\t"+vagon.k8c.durum+"\t"+vagon.k8d.durum);
		System.out.println("9\t"+vagon.k9a.durum+"\t"+vagon.k9b.durum+"\t\t"+vagon.k9c.durum+"\t"+vagon.k9d.durum);
		System.out.println("10\t"+vagon.k10a.durum+"\t"+vagon.k10b.durum+"\t\t"+vagon.k10c.durum+"\t"+vagon.k10d.durum);
		System.out.println("11\t"+vagon.k11a.durum+"\t"+vagon.k11b.durum+"\t\t"+vagon.k11c.durum+"\t"+vagon.k11d.durum);
		System.out.println("12\t"+vagon.k12a.durum+"\t"+vagon.k12b.durum+"\t\t"+vagon.k12c.durum+"\t"+vagon.k12d.durum);
		System.out.println("13\t"+vagon.k13a.durum+"\t"+vagon.k13b.durum+"\t\t"+vagon.k13c.durum+"\t"+vagon.k13d.durum);
		System.out.println("14\t"+vagon.k14a.durum+"\t"+vagon.k14b.durum+"\t\t"+vagon.k14c.durum+"\t"+vagon.k14d.durum);
		System.out.println("15\t"+vagon.k15a.durum+"\t"+vagon.k15b.durum+"\t\t"+vagon.k15c.durum+"\t"+vagon.k15d.durum);
		System.out.println("16\t"+vagon.k16a.durum+"\t"+vagon.k16b.durum+"\t\t"+vagon.k16c.durum+"\t"+vagon.k16d.durum);
		System.out.println("17\t"+vagon.k17a.durum+"\t"+vagon.k17b.durum+"\t\t"+vagon.k17c.durum+"\t"+vagon.k17d.durum);
		System.out.println("18\t"+vagon.k18a.durum+"\t"+vagon.k18b.durum+"\t\t"+vagon.k18c.durum+"\t"+vagon.k18d.durum);
		System.out.println("19\t"+vagon.k19a.durum+"\t"+vagon.k19b.durum+"\t\t"+vagon.k19c.durum+"\t"+vagon.k19d.durum);
		System.out.println("20\t"+vagon.k20a.durum+"\t"+vagon.k20b.durum+"\t\t"+vagon.k20c.durum+"\t"+vagon.k20d.durum);
		System.out.println("21\t"+vagon.k21a.durum+"\t"+vagon.k21b.durum+"\t\t"+vagon.k21c.durum+"\t"+vagon.k21d.durum);
		System.out.println("22\t"+vagon.k22a.durum+"\t"+vagon.k22b.durum+"\t\t"+vagon.k22c.durum+"\t"+vagon.k22d.durum);
		System.out.println("23\t"+vagon.k23a.durum+"\t"+vagon.k23b.durum+"\t\t"+vagon.k23c.durum+"\t"+vagon.k23d.durum);
		System.out.println("24\t"+vagon.k24a.durum+"\t"+vagon.k24b.durum+"\t\t"+vagon.k24c.durum+"\t"+vagon.k24d.durum);
		System.out.println("25\t"+vagon.k25a.durum+"\t"+vagon.k25b.durum+"\t\t"+vagon.k25c.durum+"\t"+vagon.k25d.durum);
		System.out.println("26\t"+vagon.k26a.durum+"\t"+vagon.k26b.durum+"\t\t"+vagon.k26c.durum+"\t"+vagon.k26d.durum);
		System.out.println("27\t"+vagon.k27a.durum+"\t"+vagon.k27b.durum+"\t\t"+vagon.k27c.durum+"\t"+vagon.k27d.durum);
		System.out.println("28\t"+vagon.k28a.durum+"\t"+vagon.k28b.durum+"\t\t"+vagon.k28c.durum+"\t"+vagon.k28d.durum);
		System.out.println("--------------------------------------------------");
		
		return vagon;
	}

	private static Tren vagonMenusunuGoster(Tren tren) {
		tren = new Tren();
		System.out.println("-------------------------------------------------");
		System.out.println("Vagon No-------------Boş-----------------Dolu----");
		System.out.println("-------------------------------------------------");
		System.out.println("       "+tren.v1.ad+"             "+tren.bosKoltukSay(tren.v1)+"                  "+(tren.v1.kapasite-tren.bosKoltukSay(tren.v1)));
		System.out.println("       "+tren.v2.ad+"             "+tren.bosKoltukSay(tren.v2)+"                  "+(tren.v2.kapasite-tren.bosKoltukSay(tren.v2)));
		System.out.println("       "+tren.v3.ad+"             "+tren.bosKoltukSay(tren.v3)+"                  "+(tren.v3.kapasite-tren.bosKoltukSay(tren.v3)));
		System.out.println("       "+tren.v4.ad+"             "+tren.bosKoltukSay(tren.v4)+"                  "+(tren.v4.kapasite-tren.bosKoltukSay(tren.v4)));
		System.out.println("       "+tren.v5.ad+"             "+tren.bosKoltukSay(tren.v5)+"                  "+(tren.v5.kapasite-tren.bosKoltukSay(tren.v5)));
		System.out.println("-------------------------------------------------");
		System.out.println("Vagon seçiniz: ");
		return tren;
	}

	private static byte anaMenuyuGoster() {
		byte yolcuSayisi = 0;
		try {
			Istasyon seciliBinisIstasyon = new Istasyon();
			Istasyon seciliInisIstasyon = new Istasyon();
			int i=1;
			System.out.println("YÜKSEK HIZLI TREN BİLET UYGULAMASINA HOŞGELDİNİZ!");
			System.out.println("-------------------------------------------------");
			System.out.println("--------NEREDEN------------");
			for (Istasyon ist : SabitDegerler.istasyonDizi) {
				System.out.print(i+"-)"+ist.ad+"\t");
				i++;
			}
			System.out.println("----------------------------");
			System.out.println("Nereden:");
			Scanner scanner = new Scanner(System.in);
			int neredenInt = scanner.nextInt();
			for (int j=1; j<=SabitDegerler.istasyonDizi.length; j++) {
				
					if(neredenInt==j)
					{
						seciliBinisIstasyon.ad = SabitDegerler.istasyonDizi[j-1].ad;
						seciliBinisIstasyon.guzergahlar = SabitDegerler.istasyonDizi[j-1].guzergahlar;
						seciliBinisIstasyon.yon = SabitDegerler.istasyonDizi[j-1].yon;
						System.out.print("Nereden:"+SabitDegerler.istasyonDizi[j-1].ad+"\n");
						
						Path path = Path.of("TCDD_bilet.txt");
						String eklenecekMetin =  seciliBinisIstasyon.ad;
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
						break;		
					}
			}
			System.out.println("----------------------------");
			System.out.println("Nereye:");
			
			int nereyeInt = scanner.nextInt();
			for (int j=1; j<=SabitDegerler.istasyonDizi.length; j++) {
				
					if(nereyeInt==j)
					{
						seciliInisIstasyon.ad = SabitDegerler.istasyonDizi[j-1].ad;
						seciliInisIstasyon.guzergahlar = SabitDegerler.istasyonDizi[j-1].guzergahlar;
						seciliInisIstasyon.yon = SabitDegerler.istasyonDizi[j-1].yon;
						System.out.print("Nereye:"+SabitDegerler.istasyonDizi[j-1].ad+"\n");
						
						Path path = Path.of("TCDD_bilet.txt");
						String eklenecekMetin = System.lineSeparator() + seciliInisIstasyon.ad;
						Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
						break;		
					}
			}
			System.out.println("----------------------------");
			double yon = seciliInisIstasyon.yon-seciliBinisIstasyon.yon;
			boolean tekyon = tekyonGidisDonusTercihiniSor();
			gidisDonusTarihleri(tekyon);
			
			yolcuSayisi = yolcuSayisiniSor();
			System.out.println("----------------------------");
			List<Guzergah> ortakGuzergah = new ArrayList<Guzergah>(); 
			for (Guzergah gg:seciliBinisIstasyon.guzergahlar)
			{
				for (Guzergah gd:seciliInisIstasyon.guzergahlar)
				{
					if(gg.ad.equals(gd.ad)) 
					{
						if(yon*gg.yon>0) //İstanbul yönü pozitif, Ankara'nın doğusu negatiftir. Güzergahlar da aynı şekilde (+/-) olarak ayrılmıştır.
							ortakGuzergah.add(gg);
					}
				}
			}
			System.out.println("----------------------------");
			List<Sefer> olasiSeferler = seferleriYazdir(ortakGuzergah);
			if(olasiSeferler.isEmpty()) {
				System.out.println("Uygun sefer bulunamadı!");
				System.exit(0);
			}
			else	
				System.out.println("Sefer seçiniz:");
			int seferNo = scanner.nextInt();
			Object[] seferArr = olasiSeferler.toArray();
			Object sefer = seferArr[seferNo-1];
			Sefer sfr = (Sefer) sefer;
			System.out.println(sfr.ad +" "+sfr.saat);
			
			Path path = Path.of("TCDD_bilet.txt");
			String eklenecekMetin = System.lineSeparator() + sfr.ad + System.lineSeparator()+sfr.saat;
			Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
			
		}
		catch (IOException e) {
			System.out.println("Dosya yazılırken hata meydana geldi!");
			e.printStackTrace();
		}
		finally {
			return yolcuSayisi;
		}
		
		
	}

	private static List<Sefer> seferleriYazdir(List<Guzergah> ortakGuzergah) {
		int i = 1;
		List<Sefer> olasiSeferler = new ArrayList<Sefer>();
		for (Sefer s : SabitDegerler.seferDizi) {
			for (Guzergah g : ortakGuzergah) {
				if (g.ad.equals(s.ad)) {
					olasiSeferler.add(s);
					System.out.println(i+"-)" + s.ad+" "+s.saat);
					i++;
				}
			}
		}
		return olasiSeferler;
	}

	private static byte yolcuSayisiniSor() {
		System.out.println("----------------------------");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Yolcu sayısını giriniz:");
		byte yolcuSayisi = scanner.nextByte();
		return yolcuSayisi;		
	}
	
	 

	private static void gidisDonusTarihleri(boolean tekyon) {
		try	{
			Scanner scanner = new Scanner(System.in);
			System.out.println("Gidiş tarihini giriniz (YYYY-AA-GG):");
			String gidisTarihiStr = scanner.nextLine();
			
			File myBilet = new File("TCDD_bilet.txt");
			 
			Path path = Path.of("TCDD_bilet.txt");
			String eklenecekMetin =System.lineSeparator()+ gidisTarihiStr;
			if(tekyon)
				eklenecekMetin += System.lineSeparator();
			Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
			
			
			
			LocalDate gidisTarihi = LocalDate.parse(gidisTarihiStr);
			LocalDate bugun = LocalDate.now();
			
			if(gidisTarihi.isAfter(bugun.plusDays(14))) {
				System.out.println("Çok uzak bir tarih girdiniz! Lütfen tekrar tarih giriniz:");
			}
			else if (gidisTarihi.isBefore(bugun)) {
				System.out.println("Geçmiş bir tarih girdiniz! Lütfen ileriki bir tarih giriniz:");
			}
			else
			{
				if (!tekyon) {
					
					System.out.println("Dönüş tarihini giriniz (YYYY-AA-GG):");
					String donusTarihiStr = scanner.nextLine();
					
					path = Path.of("TCDD_bilet.txt");
					eklenecekMetin = System.lineSeparator() + donusTarihiStr;
					Files.writeString(path, eklenecekMetin, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
					
					LocalDate donusTarihi = LocalDate.parse(donusTarihiStr);
					
					
					if(donusTarihi.isAfter(bugun.plusDays(14))) {
						System.out.println("Çok uzak bir tarih girdiniz! Lütfen tekrar tarih giriniz:");
					}
					else if (gidisTarihi.isBefore(bugun)) {
						System.out.println("Geçmiş bir tarih girdiniz! Lütfen ileriki bir tarih giriniz:");
					}
					
					
				}
			}
		}
		catch (IOException e){
			System.out.println("Dosya yazılırken hata meydana geldi!");
			e.printStackTrace();
		}

				
				
	}

		
	

	private static boolean tekyonGidisDonusTercihiniSor() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Tek-yön(1) veya Gidiş-dönüş(2) tercihi yapınız:");
		
		int tekyonGD = scanner.nextInt();
		
		boolean tekyon = false;
		if(tekyonGD ==1)
			tekyon = true;
		else if (tekyonGD ==2)
			tekyon = false;
		else {
			System.out.println("Lütfen geçerli bir seçim giriniz!");
			tekyonGidisDonusTercihiniSor();
		}
			
		System.out.println(tekyon?"Tekyön":"Gidiş-Dönüş");
		return tekyon;
	}

}
