public class MataKuliah09 {

    // Atribut
    String kodeMK;
    String nama;
    int sks;
    int jumlahJam;

    // Konstruktor Default
    public MataKuliah09() {
        this.kodeMK = "";
        this.nama = "";
        this.sks = 0;
        this.jumlahJam = 0;
    }

    // Konstruktor Berparameter
    public MataKuliah09(String kodeMK, String nama, int sks, int jumlahJam) {
        this.kodeMK = kodeMK;
        this.nama = nama;
        this.sks = sks;
        this.jumlahJam = jumlahJam;
    }

    // Method tampilInformasi()
    public void tampilInformasi() {
        System.out.println("Kode MK    : " + this.kodeMK);
        System.out.println("Nama MK    : " + this.nama);
        System.out.println("SKS        : " + this.sks);
        System.out.println("Jumlah Jam : " + this.jumlahJam);
        System.out.println("--------------------------");
    }

    // Method ubahSKS()
    public void ubahSKS(int sksBaru) {
        this.sks = sksBaru;
        System.out.println("SKS berhasil diubah menjadi " + this.sks);
    }

    // Method tambahJam()
    public void tambahJam(int jam) {
        this.jumlahJam += jam;
        System.out.println("Jam berhasil ditambahkan. Total jam sekarang: " + this.jumlahJam);
    }

    // Method kurangiJam()
    public void kurangiJam(int jam) {
        if (this.jumlahJam >= jam) {
            this.jumlahJam -= jam;
            System.out.println("Jam berhasil dikurangi. Total jam sekarang: " + this.jumlahJam);
        } else {
            System.out.println("Pengurangan gagal. Jam tidak mencukupi.");
        }
    }
}