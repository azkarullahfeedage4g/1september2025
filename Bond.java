public class Bond {
    public String nama;
    public double saldo, bunga;
    public int lamaBulan, sisaBulan;

    public void LamaWaktuDanBunga(int bulan) {
        if (bulan >= 0 && bulan < 12) {
            bunga = 0.005;
        } else if (bulan >= 12 && bulan < 24) {
            bunga = 0.010;
        } else if (bulan >= 24 && bulan < 36) {
            bunga = 0.015;
        } else if (bulan >= 36 && bulan < 48) {
            bunga = 0.020;
        } else if (bulan >= 48 && bulan <= 60) {
            bunga = 0.025;
        } else {
            System.out.println("Lama termin tidak valid");
            bulan = 0;
        }
        lamaBulan = bulan;
        sisaBulan = bulan;
    }

    public void tambahBunga() {
        if (sisaBulan > 0) {
            saldo += saldo * bunga / 12;
            sisaBulan--;

            System.out.println("Saldo sekarang   : " + saldo);
            System.out.println("Bunga per tahun  : " + bunga);
            System.out.println("Sisa bulan       : " + sisaBulan);
        } else {
            System.out.println("Obligasi sudah jatuh tempo");
        }
    }
}
