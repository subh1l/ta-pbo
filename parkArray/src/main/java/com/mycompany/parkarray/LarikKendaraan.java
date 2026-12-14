/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.parkarray;

/**
 *
 * @author bill
 */
public class LarikKendaraan {
    private Kendaraan[] daftar = new Kendaraan[100];
    private int count;

    public LarikKendaraan() {
        count = 0;
    }

    public LarikKendaraan(int count) {
        this.count = count;
    }
    
    public void add(Kendaraan vehicle){
        daftar[count] = vehicle;
        count++;
    }

    public Kendaraan[] getDaftar() {
        return daftar;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setDaftar(Kendaraan[] daftar) {
        this.daftar = daftar;
    }
    
    public int hitungTotalSemua() {
        int total = 0;
        for (int i = 0; i < this.count; i++) {
            total += this.daftar[i].getBiaya();
        }
        return total;
    }
}
