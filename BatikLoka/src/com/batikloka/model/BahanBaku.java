package com.batikloka.model;

import com.batikloka.exception.StokTidakCukupException;

public class BahanBaku {
    private String namaBahan;
    private double stokMeter;

    public BahanBaku(String namaBahan, double stokMeter) {
        if (stokMeter < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif");
        }
        this.namaBahan = namaBahan;
        this.stokMeter = stokMeter;
    }

    public double getStokMeter() {
        return stokMeter;
    }

    public void kurangiStok(double meter) throws StokTidakCukupException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void tambahStok(double meter) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
