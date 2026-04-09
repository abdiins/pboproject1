/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author USER
 */
import akademi.MataKuliah;

public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("24100110482", "agam", 3.4, 2);
        mhs.tampilMahasiswa();

        System.out.println("====================");

        MataKuliah mk = new MataKuliah("IF101", "Jaringan Komputer");
        mk.tampilMataKuliah();
    }
}
