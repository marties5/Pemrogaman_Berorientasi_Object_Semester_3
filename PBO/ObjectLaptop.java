public class ObjectLaptop {
    String merk;
    String prosesor;
    String ram;
    String penyimpanan;
    String ukuranLayar;
    boolean menyala;

    public void nyalakan() {
        menyala = true;
        System.out.println("Laptop " + merk + " dinyalakan.");
    }

    public void matikan() {
        menyala = false;
        System.out.println("Laptop " + merk + " dimatikan.");
    }

    public void jalankanAplikasi(String app) {
        if (menyala) {
            System.out.println("Membuka aplikasi: " + app);
        } else {
            System.out.println("Laptop belum dinyalakan!");
        }
    }

    public void tutupAplikasi(String app) {
        if (menyala) {
            System.out.println("Menutup aplikasi: " + app);
        } else {
            System.out.println("Laptop belum dinyalakan!");
        }
    }

    public void hubungkanWifi(String jaringan) {
        if (menyala) {
            System.out.println("Laptop terhubung ke WiFi: " + jaringan);
        } else {
            System.out.println("Laptop belum dinyalakan!");
        }
    }

    public void cetakInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Prosesor: " + prosesor);
        System.out.println("RAM: " + ram);
        System.out.println("Penyimpanan: " + penyimpanan);
        System.out.println("Ukuran Layar: " + ukuranLayar);
    }
}
