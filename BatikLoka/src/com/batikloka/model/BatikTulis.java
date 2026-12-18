package com.batikloka.model;

import com.batikloka.capability.DapatDikustomisasi;
import com.batikloka.exception.StatusTidakValidException;

public class BatikTulis extends ProdukBatik implements DapatDikustomisasi {
    private int tingkatKerumitan;
    private String motifKustom;

    public BatikTulis(String kodeProduk, String namaProduk, double hargaDasar, int tingkatKerumitan) {
        super(kodeProduk, namaProduk, hargaDasar);
        if (tingkatKerumitan < 1 || tingkatKerumitan > 5) {
            throw new IllegalArgumentException("Kerumitan harus 1-5");
        }
        this.tingkatKerumitan = tingkatKerumitan;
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

    @Override
    public void terapkanMotif(String namaMotif) throws StatusTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double getBiayaKustomisasi() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
