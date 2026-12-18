package com.batikloka.model;

import com.batikloka.capability.PengamatPesanan;
import com.batikloka.exception.PembayaranTidakValidException;
import com.batikloka.exception.StatusTidakValidException;
import com.batikloka.strategy.StrategiHarga;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private final String kodePesanan;
    private final Pelanggan pelanggan;
    private final ProdukBatik produk;
    private final int jumlah;
    private final StrategiHarga strategiHarga;
    private StatusPesanan status;
    private final List<PengamatPesanan> daftarPengamat;

    public Pesanan(String kodePesanan, Pelanggan pelanggan, ProdukBatik produk, int jumlah, StrategiHarga strategiHarga) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari nol");
        }
        this.kodePesanan = kodePesanan;
        this.pelanggan = pelanggan;
        this.produk = produk;
        this.jumlah = jumlah;
        this.strategiHarga = strategiHarga;
        this.status = StatusPesanan.DIBUAT;
        this.daftarPengamat = new ArrayList<>();
    }

    public ProdukBatik getProduk() {
        return produk;
    }

    public StatusPesanan getStatus() {
        return status;
    }

    public void tambahPengamat(PengamatPesanan pengamat) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double hitungTotal() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void bayar(double nominal) throws PembayaranTidakValidException, StatusTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void ubahStatus(StatusPesanan statusBaru) throws StatusTidakValidException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
