package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Model entitas transaksi pembayaran kursus.
 */
public class Pembayaran {

    private int idPembayaran;
    private int idPendaftaran;
    private LocalDateTime tanggalBayar;
    private BigDecimal nominal;
    private String metode;
    private String status;

    // Field tampilan hasil JOIN (untuk tabel pada FormPembayaran)
    private String nim;
    private String namaPeserta;
    private String namaKelas;
    private String namaKursus;

    public Pembayaran() {
    }

    public Pembayaran(int idPembayaran, int idPendaftaran, LocalDateTime tanggalBayar,
            BigDecimal nominal, String metode, String status) {
        this.idPembayaran = idPembayaran;
        this.idPendaftaran = idPendaftaran;
        this.tanggalBayar = tanggalBayar;
        this.nominal = nominal;
        this.metode = metode;
        this.status = status;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(int idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public int getIdPendaftaran() {
        return idPendaftaran;
    }

    public void setIdPendaftaran(int idPendaftaran) {
        this.idPendaftaran = idPendaftaran;
    }

    public LocalDateTime getTanggalBayar() {
        return tanggalBayar;
    }

    public void setTanggalBayar(LocalDateTime tanggalBayar) {
        this.tanggalBayar = tanggalBayar;
    }

    public BigDecimal getNominal() {
        return nominal;
    }

    public void setNominal(BigDecimal nominal) {
        this.nominal = nominal;
    }

    public String getMetode() {
        return metode;
    }

    public void setMetode(String metode) {
        this.metode = metode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNamaPeserta() {
        return namaPeserta;
    }

    public void setNamaPeserta(String namaPeserta) {
        this.namaPeserta = namaPeserta;
    }

    public String getNamaKelas() {
        return namaKelas;
    }

    public void setNamaKelas(String namaKelas) {
        this.namaKelas = namaKelas;
    }

    public String getNamaKursus() {
        return namaKursus;
    }

    public void setNamaKursus(String namaKursus) {
        this.namaKursus = namaKursus;
    }
}
