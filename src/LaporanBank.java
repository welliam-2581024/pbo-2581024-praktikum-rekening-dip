public class LaporanBank {
    private static final int LEBAR = 35;

    public void cetakJudul(String judul) {
        String kiri = "========== " + judul + " ";
        System.out.println(kiri + "=".repeat(Math.max(0, LEBAR - kiri.length())));
    }

    public void cetakDaftar(String judul, Rekening[] semua) {
        cetakJudul(judul);
        for (Rekening r : semua) {
            System.out.printf("%s | %-6s | %12s%n",
                    r.getNomor(), r.getPemilik(), Rekening.rupiah(r.getSaldo()));
            System.out.println("      " + r.keterangan());
        }
    }

    public void cetakTotal(Rekening[] semua) {
        int total = 0;
        for (Rekening r : semua) {
            total += r.getSaldo();
        }
        System.out.println("-".repeat(LEBAR));
        System.out.println("Total dana bank : " + Rekening.rupiah(total));
    }

    public void barisKosong() {
        System.out.println();
    }
}
