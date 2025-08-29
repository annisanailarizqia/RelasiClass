/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matakuliah;

/**
 *
 * @author user
 */
public class RelasiMahasiswaMain {
    public static void main (String [] a){
        MataKuliah mk1 = new MataKuliah ("OOP", 7);
        MataKuliah mk2 = new MataKuliah ("Basis data", 6);
        MataKuliah mk3 = new MataKuliah ("Bahasa Inggris", 3);
        MataKuliah mkArr []= {mk1, mk2, mk3};
        Mahasiswa mhs = new Mahasiswa("Raisa", mkArr);
        mhs.tampilData();
    }
}
