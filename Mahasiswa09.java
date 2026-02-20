public class Mahasiswa09 {
  String nim;
  String nama;
  String kelas;
  double ipk;

  public Mahasiswa09() {
  }

  public Mahasiswa09(String nm, String nim, double ipk, String kls) {
    nama = nm;
    this.nim = nim;
    this.ipk = ipk;
    kelas = kls;
  }

  void tampilkanInformasi() {
    System.out.println("Nama: " + nama);
    System.out.println("NIM: " + nim);
    System.out.println("IPK: " + ipk);
    System.out.println("Kelas: " + kelas);
  }

  void ubahKelas(String kelasBaru) {
    kelas = kelasBaru;
  }

  void updateIpk(double ipkBaru) {
    if (ipkBaru <= 0.0 || ipkBaru >= 4.0) {
      System.out.println("IPK tidak valid");
      return;
    }

    ipk = ipkBaru;
  }

  String nilaiKinerja(double ipk) {
    if (ipk >= 3.5) {
      return "Kinerja Sangat Baik";
    } else if (ipk >= 3.0) {
      return "Kinerja Baik";
    } else if (ipk >= 2.0) {
      return "Kinerja Cukup";
    } else {
      return "Kinerja Kurang";
    }
  }
}