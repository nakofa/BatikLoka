package com.batikloka.model;

public abstract class Pengguna {
    private final String idPengguna;
    private String nama;
    private String noHp;

    public Pengguna(String idPengguna, String nama, String noHp) {
        if (idPengguna == null || nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("ID dan nama wajib diisi");
        }
        if (noHp == null || !noHp.matches("\\d{10,13}")) {
            throw new IllegalArgumentException("Nomor HP harus 10-13 digit");
        }
        this.idPengguna = idPengguna;
        this.nama = nama;
        this.noHp = noHp;
    }

    public String getIdPengguna() {
        return idPengguna;
    }

    public String getNama() {
        return nama;
    }

    public abstract String getPeran();
}
