/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package processor;

/**
 *
 * @author user
 */
public class Main {
    public static void main (String[] args){
        Processor p = new Processor("Intel P4", 3, 1.8);
        Laptop l = new Laptop("Thosiba", p);
        l.tampilData();
        
        Laptop l1 = new Laptop ("HP", new Processor("AMD Turion", 2.2, 1.6));
        l1.tampilData();
        
    }
    
}
