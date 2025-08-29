/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matakuliah;

/**
 *
 * @author user
 */
public class Mahasiswa {
    public String namaMhs;
    public MataKuliah[] mk;
    
    public Mahasiswa(){
    }
  
    public Mahasiswa(String nm, MataKuliah[] kul){
    namaMhs = nm;
    mk = kul;
    }
    
    public void tampilData(){
    System.out.println("Nama Mhs = "+namaMhs);
    for (int i=0; i<mk.length; i++){
        mk[i].tampilData();
    }
    }
}
