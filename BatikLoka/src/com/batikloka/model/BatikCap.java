package com.batikloka.model;

public class BatikCap extends ProdukBatik {
    private String kodeCanting;
    private int jumlahWarna;

    public BatikCap(String kodeProduk, String namaProduk, double hargaDasar, String kodeCanting, int jumlahWarna) {
        super(kodeProduk, namaProduk, hargaDasar);
        if (jumlahWarna < 1) {
            throw new IllegalArgumentException("Minimal satu warna");
        }
        this.kodeCanting = kodeCanting;
        this.jumlahWarna = jumlahWarna;
    }

    @Override
    public double hitungHargaJual() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double kebutuhanKainMeter() {
        return 2.5;
    }

    @Override
    public boolean periksaMutu() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
