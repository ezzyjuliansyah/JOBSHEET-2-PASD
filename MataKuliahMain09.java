public class MataKuliahMain09 {

    public static void main(String[] args) {

        MataKuliah09 mk1 = new MataKuliah09();
        mk1.kodeMK = "IF101";
        mk1.nama = "Pemrograman Dasar";
        mk1.sks = 3;
        mk1.jumlahJam = 6;

        MataKuliah09 mk2 = new MataKuliah09("IF202", "Struktur Data", 4, 8);

        System.out.println("=== DATA AWAL ===");
        mk1.tampilInformasi();
        mk2.tampilInformasi();

        System.out.println("=== PERUBAHAN MK1 ===");
        mk1.ubahSKS(4);
        mk1.tambahJam(2);
        mk1.kurangiJam(3);
        mk1.kurangiJam(10);

        System.out.println("=== DATA AKHIR ===");
        mk1.tampilInformasi();
        mk2.tampilInformasi();
    }
}
