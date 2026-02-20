public class DosenMain09 {
    public static void main(String[] args) {

        Dosen09 dosen1 = new Dosen09();
        dosen1.idDosen = " 12345 ";
        dosen1.nama = " Ezzy ";
        dosen1.statusAktif = true ;
        dosen1.tahunBergabung = 2020 ;
        dosen1.bidangKeahlian = "Struktur Data";

        Dosen09 dosen2 = new Dosen09("1234567","Faqih",false,2020,"Struktur Data");

        System.out.println("INFORMASI DOSEN ");
        System.out.println("------------");
        dosen1.tampilInformasi();
        dosen2.tampilInformasi();

        System.out.println("AKTIF ATAU TIDAK ");
        System.out.println("--------------");
        dosen1.setStatusAktif();
        dosen2.setStatusAktif();

        System.out.println("MASA KERJA ");
        System.out.println("-------------");
        int d1 = dosen1.hitungMasaKerja(2025);
        int d2 = dosen2.hitungMasaKerja(2024);
        System.out.println("DOSEN 1 ADALAH "+d1+ " TAHUN ");
        System.out.println("DOSEN 2 ADALAH "+d2+ " TAHUN ");

        System.out.println("KEAHLIAN ");
        System.out.println("-------------");
        dosen1.ubahKeahlian(" PEMROGRAMAN DASAR ");
        dosen2.ubahKeahlian("BAHASA INGGRIS ");
    }
}
