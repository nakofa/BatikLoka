import java.util.List;

/** ILUSTRASI perilaku polimorfik (di luar skeleton, tidak termasuk penilaian Teori PBO). */
public class DemoBatikLoka {
    static abstract class Produk {
        final String nama; final double dasar;
        Produk(String n, double d) { nama = n; dasar = d; }
        abstract double hargaJual();
    }
    static class Tulis extends Produk {
        Tulis() { super("Batik Tulis Parijoto", 500_000); }
        double hargaJual() { return dasar * 1.6; }
    }
    static class Cap extends Produk {
        Cap() { super("Batik Cap Menara", 150_000); }
        double hargaJual() { return dasar * 1.2; }
    }
    interface Strategi { double total(double harga, int n); }
    interface Pengamat { void notifikasi(String status); }

    public static void main(String[] args) {
        Strategi retail = (h, n) -> h * n;
        Strategi grosir = (h, n) -> h * n * (n >= 10 ? 0.9 : 1.0);
        Pengamat pelanggan = s -> System.out.println("  [Notifikasi Pelanggan] status: " + s);

        for (Produk p : List.of(new Tulis(), new Cap())) {
            System.out.printf("%n%s | harga satuan Rp%,.0f%n", p.nama, p.hargaJual());
            System.out.printf("  12 helai retail : Rp%,.0f%n", retail.total(p.hargaJual(), 12));
            System.out.printf("  12 helai grosir : Rp%,.0f%n", grosir.total(p.hargaJual(), 12));
            for (String s : List.of("DIBAYAR", "DIPRODUKSI", "SELESAI")) pelanggan.notifikasi(s);
        }
    }
}
