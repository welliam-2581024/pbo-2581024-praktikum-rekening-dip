public class Giro extends Rekening implements BisaDitarik {
    private int batasOverdraft;

    public Giro(String nomor, String pemilik, int saldo, int batasOverdraft) {
        super(nomor, pemilik, saldo);
        this.batasOverdraft = batasOverdraft;
    }

    @Override
    public int biayaAdminBulanan() {
        return 15_000;
    }

    @Override
    public boolean tarik(int jumlah) {
        if (jumlah <= saldo + batasOverdraft) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    @Override
    public String keterangan() {
        return "Giro, batas overdraft " + rupiah(batasOverdraft);
    }
}
