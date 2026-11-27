public class BankSolid {
    public static void main(String[] args) {
        Tabungan ani = new Tabungan("101", "Ani", 1_000_000, 2.5);
        Tabungan citra = new Tabungan("102", "Citra", 300_000, 2.0);
        Giro budi = new Giro("201", "Budi", 200_000, 500_000);
        Deposito dewi = new Deposito("301", "Dewi", 5_000_000, 4.0);

        Rekening[] semua = { ani, citra, budi, dewi };
        BerBunga[] berbunga = { ani, citra, dewi };
        BisaDitarik[] bisaDitarik = { ani, citra, budi };

        //BisaDitarik[] salah = { ani, dewi };
        //pesan error :
        //java: incompatible types: Tabungan cannot be converted to BisaDitarik

        // Ketentuan 7: untuk mengganti Email menjadi SMS hanya 1 baris yang diubah,
        // yaitu new EmailNotifikasi() menjadi new SmsNotifikasi().
        // ProsesAkhirBulan tidak diubah sama sekali.
        Notifikasi notifikasi = new EmailNotifikasi();

        LaporanBank laporan = new LaporanBank();
        ProsesAkhirBulan proses = new ProsesAkhirBulan(notifikasi);

        laporan.cetakDaftar("REKENING AWAL", semua);
        laporan.barisKosong();

        laporan.cetakJudul("AKHIR BULAN");
        proses.potongBiayaAdmin(semua);
        proses.tambahBunga(berbunga);
        proses.autodebet(bisaDitarik, 50_000);
        laporan.barisKosong();

        laporan.cetakDaftar("REKENING AKHIR", semua);
        laporan.cetakTotal(semua);
    }
}