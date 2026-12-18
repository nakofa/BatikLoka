package com.batikloka.controller;

import com.batikloka.model.*;
import com.batikloka.exception.StatusTidakValidException;
import com.batikloka.exception.StokTidakCukupException;
import com.batikloka.strategy.StrategiHarga;
import java.util.ArrayList;
import java.util.List;

public class SanggarBatik {
    private final String namaSanggar;
    private final BahanBaku kainMori;
    private final List<Pengrajin> daftarPengrajin;
    private final List<Pesanan> daftarPesanan;

    public SanggarBatik(String namaSanggar, BahanBaku kainMori) {
        this.namaSanggar = namaSanggar;
        this.kainMori = kainMori;
        this.daftarPengrajin = new ArrayList<>();
        this.daftarPesanan = new ArrayList<>();
    }

    public void daftarkanPengrajin(Pengrajin pengrajin) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public Pesanan buatPesanan(Pelanggan pelanggan, ProdukBatik produk, int jumlah, StrategiHarga strategi) throws StokTidakCukupException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void produksi(Pesanan pesanan, Pengrajin pengrajin) throws StatusTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
