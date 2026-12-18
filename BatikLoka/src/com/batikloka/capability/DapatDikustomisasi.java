package com.batikloka.capability;

import com.batikloka.exception.StatusTidakValidException;

public interface DapatDikustomisasi {
    void terapkanMotif(String namaMotif) throws StatusTidakValidException;
    double getBiayaKustomisasi();
}
