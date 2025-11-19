/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author user
 */
    public class Vivipar extends Hewan {
    int jumlahAnak;

    @Override
    public void tampilData() {
        super.tampilData();
        System.out.println("Jumlah Anak: " + jumlahAnak);
    }
}

