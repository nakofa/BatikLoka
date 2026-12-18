package com.batikloka.model;

public abstract class ProdukBatik {
    private final String kodeProduk;
    private String namaProduk;
    private double hargaDasar;

    public ProdukBatik(String kodeProduk, String namaProduk, double hargaDasar) {
        if (hargaDasar <= 0) {
            throw new IllegalArgumentException("Harga dasar harus positif");
        }
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.hargaDasar = hargaDasar;
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public abstract double hitungHargaJual();
    public abstract double kebutuhanKainMeter();
    public abstract boolean periksaMutu();
}
