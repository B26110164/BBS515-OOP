public class Main{
    public static void main(String[] args){
        Resepsiyonist res1 = new Resepsiyonist("Ayşe Demir",32000.0, "Gündüz");
        TemizlikGorevlisi tg1 = new TemizlikGorevlisi("Mehmet Kaya", 28000.0, "3. Kat");

        res1.bilgileriYazdir();
        System.out.println("----------------------");
        tg1.bilgileriYazdir();
    }
}