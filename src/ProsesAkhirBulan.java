public class ProsesAkhirBulan {

    public void potongBiayaAdmin(Rekening[] semua) {
        for (Rekening r : semua) {
            int biaya = r.potongBiayaAdmin();
            cetakBaris(r.getNomor(), "biaya admin", Rekening.rupiah(biaya));
        }
    }

    public void tambahBunga(BerBunga[] berbunga) {
        for (BerBunga b : berbunga) {
            int bunga = b.tambahBunga();
            cetakBaris(b.getNomor(), "bunga", Rekening.rupiah(bunga));
        }
    }

    public void autodebet(BisaDitarik[] daftar, int jumlah) {
        for (BisaDitarik r : daftar) {
            boolean berhasil = r.tarik(jumlah);
            cetakBaris(r.getNomor(), "autodebet", berhasil ? Rekening.rupiah(jumlah) : "gagal");
        }
    }

    private void cetakBaris(String nomor, String label, String nilai) {
        System.out.printf("%s %-13s: %s%n", nomor, label, nilai);
    }
}
