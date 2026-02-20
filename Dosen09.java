public class Dosen09 {

    String idDosen;
    String nama;
    boolean statusAktif;
    int tahunBergabung;
    String bidangKeahlian;

    public Dosen09() {
    }

    public Dosen09(String idDosen,String nama,boolean statusAktif,int tahunBergabung,String bidangKeahlian) {
        this.idDosen = idDosen;
        this.nama = nama;
        this.statusAktif = statusAktif;
        this.tahunBergabung = tahunBergabung;
        this.bidangKeahlian = bidangKeahlian;
    } 

    public  void tampilInformasi () {
        System.out.println("ID DOSEN : " + this.idDosen);
        System.out.println("NAMA   : " + this.nama);
        System.out.println("STATUS AKTIF ATAU TIDAK : " + (this.statusAktif? "AKTIF": "TIDAK AKTIF"));
        System.out.println("TAHUN : " + this.tahunBergabung);
        System.out.println("BIDANG : " + this.bidangKeahlian);
    }

    public void setStatusAktif () {
        if (this.statusAktif) {
            System.out.println("DOSEN 1 AKTIF");
        } else {
            System.out.println("DOSEN 2 TIDAK AKTIF");
        }
    }

    public int hitungMasaKerja (int tahunSkarang) {
        int masaKerja =  tahunSkarang - this.tahunBergabung;
        return masaKerja;
    }

    public void ubahKeahlian (String N) {
        this.bidangKeahlian = N ;
        System.out.println("KEAHLIAN SUDAH DIUBAH: " + this.bidangKeahlian);
    }

}


