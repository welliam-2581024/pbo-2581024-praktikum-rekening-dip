import java.util.Locale;

public class Tabungan extends Rekening implements BerBunga, BisaDitarik {
    private double bungaPersen;

    public Tabungan(String nomor, String pemilik, int saldo, double bungaPersen) {
        super(nomor, pemilik, saldo);
        this.bungaPersen = bungaPersen;
    }

    @Override
    public int biayaAdminBulanan() {
        return saldo >= 1_000_000 ? 0 : 5_000;
    }

    @Override
    public int tambahBunga() {
        int bunga = (int) Math.round(saldo * bungaPersen / 100);
        saldo += bunga;
        return bunga;
    }

    @Override
    public boolean tarik(int jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    @Override
    public String keterangan() {
        return String.format(Locale.US, "Tabungan, bunga %.1f%% per bulan", bungaPersen);
    }
}
