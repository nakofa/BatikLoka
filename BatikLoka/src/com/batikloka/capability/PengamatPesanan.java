package com.batikloka.capability;

import com.batikloka.model.StatusPesanan;

public interface PengamatPesanan {
    void terimaNotifikasi(String kodePesanan, StatusPesanan status);
}
