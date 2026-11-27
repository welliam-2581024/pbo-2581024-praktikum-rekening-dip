import java.util.Locale;

public class Deposito extends Rekening implements BerBunga {
    private double bungaPersen;

    public Deposito(String nomor, String pemilik, int saldo, double bungaPersen) {
        super(nomor, pemilik, saldo);
        this.bungaPersen = bungaPersen;
    }

    @Override
    public int biayaAdminBulanan() {
        return 0;
    }

    @Override
    public int tambahBunga() {
        int bunga = (int) Math.round(saldo * bungaPersen / 100);
        saldo += bunga;
        return bunga;
    }

    // Versi salah (melanggar LSP): melempar exception, sehingga autodebet berhenti di tengah jalan.
    //
    //     throw new UnsupportedOperationException("Deposito tidak bisa ditarik");
    //
    // Hasil saat dijalankan:
    // Exception in thread "main" java.lang.UnsupportedOperationException: Deposito tidak bisa ditarik
    //
    // Versi benar: patuhi kontrak Rekening.tarik (false kalau gagal, tidak pernah melempar exception).
    @Override
    public boolean tarik(int jumlah) {
        return false;
    }

    @Override
    public String keterangan() {
        return String.format(Locale.US, "Deposito, bunga %.1f%% per bulan", bungaPersen);
    }
}
