package com.batikloka.strategy;

public class HargaGrosir implements StrategiHarga {
    @Override
    public double hitungTotal(double hargaSatuan, int jumlah) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getNama() {
        return "GROSIR";
    }
}
