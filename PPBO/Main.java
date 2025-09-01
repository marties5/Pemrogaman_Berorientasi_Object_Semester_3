class Laptop {
    String merk;
    String prosesor;
    int ram;
    int penyimpanan;
    double ukuranLayar;

    void nyalakan() {
        System.out.println("Laptop menyala");
    }

    void matikan() {
        System.out.println("Laptop mati");
    }

    void jalankanAplikasi(String app) {
        System.out.println(app + " dijalankan");
    }

    void tutupAplikasi(String app) {
        System.out.println(app + " ditutup");
    }

    void hubungkanWifi(String jaringan) {
        System.out.println("Terhubung ke WiFi: " + jaringan);
    }
}

public class Main {
    public static void main(String[] args) {
        
        Laptop laptopSaya = new Laptop();

        
        laptopSaya.merk = "HP Pavilion";
        laptopSaya.prosesor = "Ryzen 5 5500";
        laptopSaya.ram = 16;
        laptopSaya.penyimpanan = 512;
        laptopSaya.ukuranLayar = 14;

        
        laptopSaya.nyalakan();
        laptopSaya.hubungkanWifi("IndiHome");
        laptopSaya.jalankanAplikasi("Google Chrome");
        laptopSaya.tutupAplikasi("Google Chrome");
        laptopSaya.matikan();
    }
}
