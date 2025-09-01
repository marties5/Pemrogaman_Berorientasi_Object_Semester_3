public class BukuStruktural {

    public static void main(String[] args) {
        String judul1 = "Laskar Pelangi";
        String penulis1 = "Andrea Hirata";
        int tahun1 = 2005;
        String judul2 = "Bumi Manusia";
        String penulis2 = "Pramoedya Ananta Toer";
        int tahun2 = 1980;
        String judul3 = "Negeri 5 Menara";
        String penulis3 = "Ahmad Fuadi";
        int tahun3 = 2009;
        String judul4 = "Ayat-Ayat Cinta";
        String penulis4 = "Habiburrahman El Shirazy";
        int tahun4 = 2004;
        String judul5 = "Perahu Kertas";
        String penulis5 = "Dewi Lestari";
        int tahun5 = 2009;
        String judul6 = "Koala Kumal";
        String penulis6 = "Raditya Dika";
        int tahun6 = 2015;
        String judul7 = "Dilan 1990";
        String penulis7 = "Pidi Baiq";
        int tahun7 = 2014;
        String judul8 = "Sang Pemimpi";
        String penulis8 = "Andrea Hirata";
        int tahun8 = 2006;
        String judul9 = "Marmut Merah Jambu";
        String penulis9 = "Raditya Dika";
        int tahun9 = 2010;
        String judul10 = "Cantik Itu Luka";
        String penulis10 = "Eka Kurniawan";
        int tahun10 = 2002;

        tampilkanData(1, judul1, penulis1, tahun1);
        bacaBuku(judul1, penulis1);
        tutupBuku(judul1);

        tampilkanData(2, judul2, penulis2, tahun2);
        bacaBuku(judul2, penulis2);
        tutupBuku(judul2);

        tampilkanData(3, judul3, penulis3, tahun3);
        bacaBuku(judul3, penulis3);
        tutupBuku(judul3);

        tampilkanData(4, judul4, penulis4, tahun4);
        bacaBuku(judul4, penulis4);
        tutupBuku(judul4);

        tampilkanData(5, judul5, penulis5, tahun5);
        bacaBuku(judul5, penulis5);
        tutupBuku(judul5);

        tampilkanData(6, judul6, penulis6, tahun6);
        bacaBuku(judul6, penulis6);
        tutupBuku(judul6);

        tampilkanData(7, judul7, penulis7, tahun7);
        bacaBuku(judul7, penulis7);
        tutupBuku(judul7);

        tampilkanData(8, judul8, penulis8, tahun8);
        bacaBuku(judul8, penulis8);
        tutupBuku(judul8);

        tampilkanData(9, judul9, penulis9, tahun9);
        bacaBuku(judul9, penulis9);
        tutupBuku(judul9);

        tampilkanData(10, judul10, penulis10, tahun10);
        bacaBuku(judul10, penulis10);
        tutupBuku(judul10);
    }

    public static void tampilkanData(int nomor, String judul, String penulis, int tahun) {
        System.out.println("\nData Buku " + nomor);
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahun);
    }

    public static void bacaBuku(String judul, String penulis) {
        System.out.println("Membaca buku \"" + judul + "\" karya " + penulis);
    }

    public static void tutupBuku(String judul) {
        System.out.println("Menutup buku \"" + judul + "\"");
    }
}
