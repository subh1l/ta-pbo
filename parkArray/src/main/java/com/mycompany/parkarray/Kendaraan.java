/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.parkarray;

/**
 *
 * @author bill
 */
abstract public class Kendaraan {
    protected String plat;
    protected String lokasi;
    protected Person pemilik;
    protected Waktu datang;
    protected Waktu pulang;

    public Kendaraan() {
    }

    public Kendaraan(String plat, String lokasi, Person pemilik, Waktu datang, Waktu pulang) {
        this.plat = plat;
        this.lokasi = lokasi;
        this.pemilik = pemilik;
        this.datang = datang;
        this.pulang = pulang;
    }

    public String getLokasi() {
        return lokasi;
    }

    public Person getPemilik() {
        return pemilik;
    }

    public String getPlat() {
        return plat;
    }

    public Waktu getDatang() {
        return datang;
    }

    public Waktu getPulang() {
        return pulang;
    }

    public void setDatang(Waktu datang) {
        this.datang = datang;
    }

    public void setPulang(Waktu pulang) {
        this.pulang = pulang;
    }
    
    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setPemilik(Person pemilik) {
        this.pemilik = pemilik;
    }

    public void setPlat(String plat) {
        this.plat = plat;
    }
    
    public String getNamaPemilik(){
        return this.pemilik.nama;
    }
    
    public int hitDurasi(){
        Waktu durasi = this.datang.selisih(this.pulang);
        int lama = durasi.getJam();
        if(durasi.getDetik() > 0 || durasi.getMenit() > 0){
            lama++;
        }
        return lama;
    }
    
    public abstract String getJenis();
    
    public abstract double getBiaya();
}
