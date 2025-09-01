
public class ObjectMobil {
    String merk;
    String warna;
    int tahun;
    int kecepatanMaksimal;
    String bahanBakar;
    boolean mesinNyala;
    int kecepatan;

    public void nyalakanMesin() {
        if (!mesinNyala) {
            mesinNyala = true;
            System.out.println("Mesin mobil " + merk + " dinyalakan.");
        } else {
            System.out.println("Mesin sudah menyala.");
        }
    }

    public void matikanMesin() {
        if (mesinNyala) {
            mesinNyala = false;
            kecepatan = 0;
            System.out.println("Mesin mobil " + merk + " dimatikan.");
        } else {
            System.out.println("Mesin sudah mati.");
        }
    }

    public int gas(int increment) {
        if (mesinNyala) {
            kecepatan += increment;
            if (kecepatan > kecepatanMaksimal) {
                kecepatan = kecepatanMaksimal;
            }
            System.out.println("Kecepatan sekarang: " + kecepatan + " km/jam");
        } else {
            System.out.println("Mesin belum dinyalakan!");
        }
        return kecepatan;
    }

    public int rem(int decrement) {
        if (mesinNyala) {
            kecepatan -= decrement;
            if (kecepatan < 0) {
                kecepatan = 0;
            }
            System.out.println("Kecepatan sekarang: " + kecepatan + " km/jam");
        } else {
            System.out.println("Mesin belum dinyalakan!");
        }
        return kecepatan;
    }

    public void klakson() {
        System.out.println("Beep! Beep!");
    }

    public void cetakInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
        System.out.println("Tahun: " + tahun);
        System.out.println("Bahan Bakar: " + bahanBakar);
        System.out.println("Kecepatan Maksimal: " + kecepatanMaksimal + " km/jam");
        System.out.println("Kecepatan Sekarang: " + kecepatan + " km/jam");
    }
}
