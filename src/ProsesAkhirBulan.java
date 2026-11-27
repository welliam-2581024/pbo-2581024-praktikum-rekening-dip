public class ProsesAkhirBulan {
    private final Notifikasi notifikasi;

    public ProsesAkhirBulan(Notifikasi notifikasi) {
        this.notifikasi = notifikasi;
    }

    public void potongBiayaAdmin(Rekening[] semua) {
        for (Rekening r : semua) {
            int biaya = r.potongBiayaAdmin();
            notifikasi.kirim(r.getNomor(), "biaya admin " + Rekening.rupiah(biaya));
        }
    }

    public void tambahBunga(BerBunga[] berbunga) {
        for (BerBunga b : berbunga) {
            int bunga = b.tambahBunga();
            notifikasi.kirim(b.getNomor(), "bunga " + Rekening.rupiah(bunga));
        }
    }

    public void autodebet(BisaDitarik[] daftar, int jumlah) {
        for (BisaDitarik r : daftar) {
            String hasil = r.tarik(jumlah) ? "berhasil" : "gagal";
            notifikasi.kirim(r.getNomor(), "autodebet " + Rekening.rupiah(jumlah) + " " + hasil);
        }
    }
}