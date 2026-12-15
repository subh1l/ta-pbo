/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.gajiqueue;

/**
 *
 * @author bill
 */
public class Waktu {
    private int jam;
    private int menit;
    private int detik;

    public Waktu() {
    }

    public Waktu(int jam, int menit, int detik) {
        this.jam = jam;
        this.menit = menit;
        this.detik = detik;
    }

    public int getDetik() {
        return detik;
    }

    public int getJam() {
        return jam;
    }

    public int getMenit() {
        return menit;
    }

    public void setDetik(int detik) {
        this.detik = detik;
    }

    public void setJam(int jam) {
        this.jam = jam;
    }

    public void setMenit(int menit) {
        this.menit = menit;
    }
    
    public int toSecond() {
        return (this.jam * 3600) + (this.menit * 60) + this.detik;
    }

    public Waktu toWaktu(int second) {
        Waktu temp = new Waktu();

        temp.jam = second / 3600;
        second %= 3600;
        temp.menit = second / 60;
        temp.detik = second % 60;

        return temp;
    }

    public Waktu selisih(Waktu akhir) {
        Waktu temp = new Waktu();
        int sAwal = this.toSecond();
        int sAkhir = akhir.toSecond();

        if (sAkhir <= sAwal) {
            sAkhir += 24 * 3600;
        }
        return temp.toWaktu(sAkhir - sAwal);
    }
    
    public String printFormat(){
        return String.format("%02d:%02d:%02d", this.jam, this.menit, this.detik);
    }
}
