package com.batikloka.model;

import com.batikloka.capability.PengamatPesanan;

public class Pelanggan extends Pengguna implements PengamatPesanan {
    private String alamat;

    public Pelanggan(String idPengguna, String nama, String noHp, String alamat) {
        super(idPengguna, nama, noHp);
        if (alamat == null || alamat.isBlank()) {
            throw new IllegalArgumentException("Alamat wajib diisi");
        }
        this.alamat = alamat;
    }

    @Override
    public String getPeran() {
        return "PELANGGAN";
    }

    @Override
    public void terimaNotifikasi(String kodePesanan, StatusPesanan status) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
