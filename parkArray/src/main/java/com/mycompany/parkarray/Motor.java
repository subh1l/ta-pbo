/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.parkarray;

/**
 *
 * @author bill
 */
public class Motor extends Kendaraan{

    public Motor() {
    }
    
    public Motor(String plat, String lokasi, Person pemilik, Waktu datang, Waktu pulang) {
        super(plat, lokasi, pemilik, datang, pulang);
    }

    @Override
    public double getBiaya() {
        return this.hitDurasi() * 2000;
    }

    @Override
    public String getJenis() {
        return "Motor";
    }
    
}
