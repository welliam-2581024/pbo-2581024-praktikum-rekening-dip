public abstract class Rekening {
    protected String nomor;
    protected String pemilik;
    protected int saldo;

    public Rekening(String nomor, String pemilik, int saldo) {
        this.nomor = nomor;
        this.pemilik = pemilik;
        this.saldo = saldo;
    }

    public String getNomor() {
        return nomor;
    }

    public String getPemilik() {
        return pemilik;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setor(int jumlah) {
        saldo += jumlah;
    }

    // Kontrak tarik: true kalau berhasil, false kalau gagal, tidak pernah melempar exception.
    public boolean tarik(int jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    // Janji: setiap jenis rekening wajib menyebut biaya admin bulanannya.
    public abstract int biayaAdminBulanan();

    // Janji: setiap jenis rekening wajib menjelaskan dirinya (baris kedua laporan).
    public abstract String keterangan();

    public int potongBiayaAdmin() {
        int biaya = biayaAdminBulanan();
        saldo -= biaya;
        return biaya;
    }

    // Pemformat angka: 1000000 -> "Rp1.000.000"
    public static String rupiah(int jumlah) {
        String digit = String.valueOf(Math.abs((long) jumlah));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < digit.length(); i++) {
            if (i > 0 && (digit.length() - i) % 3 == 0) {
                sb.append('.');
            }
            sb.append(digit.charAt(i));
        }
        return (jumlah < 0 ? "-" : "") + "Rp" + sb;
    }
}
