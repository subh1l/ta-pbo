/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.gajiqueue;

/**
 *
 * @author bill
 */
public class Pegawai extends Person{
    private String nip;
    private int golongan;
    private Waktu datang;
    private Waktu pulang;

    public Pegawai() {
    }

    public Pegawai(String nip, int golongan, Waktu datang, Waktu pulang, String nama, String alamat) {
        super(nama, alamat);
        this.nip = nip;
        this.golongan = golongan;
        this.datang = datang;
        this.pulang = pulang;
    }

    public Waktu getDatang() {
        return datang;
    }

    public int getGolongan() {
        return golongan;
    }

    public String getNip() {
        return nip;
    }

    public Waktu getPulang() {
        return pulang;
    }

    public void setDatang(Waktu datang) {
        this.datang = datang;
    }

    public void setGolongan(int golongan) {
        this.golongan = golongan;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public void setPulang(Waktu pulang) {
        this.pulang = pulang;
    }
    
    public double gaji(){
        double gapok = 0;
        switch (this.golongan){
            case 1:
                gapok = 150000;
                break;
            case 2:
                gapok = 200000;
                break;
            case 3:
                gapok = 400000;
                break;
            case 4:
                gapok = 500000;
                break;
            default:
                break;
        }
        return gapok;
    }

    public double tarifLembur(){
        double tarif = 0;
        switch (this.golongan){
            case 1:
                tarif = 50000;
                break;
            case 2:
                tarif = 75000;
                break;
            case 3:
                tarif = 150000;
                break;
            case 4:
                tarif = 200000;
                break;
            default:
                break;
        }
        return tarif;
    }

    public double upahLembur(){
        return this.tarifLembur()*(this.hitLembur().toSecond()/3600);
    }

    public double hitTotal(){
        return this.gaji() + this.upahLembur();
    }

    public String status(){
        String status;
        if(this.hitLama().getJam() >= 8){
            status = "ok";
        }else{
            status = "peringatan";
        }
        return status;
    }

    public Waktu hitLama(){
        return this.datang.selisih(this.pulang);
    }

    public Waktu hitLembur(){
        Waktu lembur = new Waktu();
        int temp = this.hitLama().toSecond() - (8*3600);

        if(temp < 0){
            lembur = new Waktu(0, 0, 0);
        }else{
            lembur = lembur.toWaktu(temp);
        }
        return lembur;
    }
}
