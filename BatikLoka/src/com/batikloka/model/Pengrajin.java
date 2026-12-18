package com.batikloka.model;

import com.batikloka.exception.StatusTidakValidException;

public class Pengrajin extends Pengguna {
    private String keahlian;

    public Pengrajin(String idPengguna, String nama, String noHp, String keahlian) {
        super(idPengguna, nama, noHp);
        this.keahlian = keahlian;
    }

    @Override
    public String getPeran() {
        return "PENGRAJIN";
    }

    public void kerjakan(Pesanan pesanan) throws StatusTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
