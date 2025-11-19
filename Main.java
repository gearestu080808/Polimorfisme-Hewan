/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author user
 */
public class Main {
   public static void main(String[] args) {
        Hewan h = new Hewan();
        Ovipar o = new Ovipar();
        Vivipar v = new Vivipar();
        Ovovivipar ov = new Ovovivipar();
        h = v;
        
        
        System.out.println("==============================");
        o.nama = "Bebek";
        o.jenisPerkembangbiakan = "Ovipar";
        o.jumlahTelur = 8;
        o.tampilData();
        System.out.println("------------------------------");
        

        v.nama = "Sapi";
        v.jenisPerkembangbiakan = "Vivipar";
        v.jumlahAnak = 1;
        h.tampilData();
        System.out.println("------------------------------");

        
        ov.nama = "Ikan Pari";
        ov.jenisPerkembangbiakan = "Ovovivipar";
        ov.tempatTumbuh = "Dalam Induk";
        ov.tampilData();


        Hewan[] arrHewan = new Hewan[3];
        arrHewan[0] = o;
        arrHewan[1] = v;
        arrHewan[2] = ov;

        System.out.println("===============================");
        arrHewan[0].tampilData();
        System.out.println("-------------------------------");
        arrHewan[1].tampilData();
        System.out.println("-------------------------------");
        arrHewan[2].tampilData();
        System.out.println("===============================");
        
        cetakHewan(o);
        cetakHewan(v);
        cetakHewan(ov);
    }
        
         public static void cetakHewan(Hewan h) {
        if (h instanceof Vivipar) {
            Vivipar v = (Vivipar) h;  // casting
            System.out.println(h.nama + " melahirkan " + v.jumlahAnak + " anak.");
            System.out.println("--------------------------------");
        }
        else if (h instanceof Ovipar) {
            Ovipar o = (Ovipar) h;
            System.out.println(h.nama + " bertelur sebanyak " + o.jumlahTelur + " butir.");
            System.out.println("--------------------------------");
    }
        else if (h instanceof Ovovivipar) {
            Ovovivipar ov = (Ovovivipar) h;
            System.out.println(h.nama + " berkembang biak di " + ov.tempatTumbuh + ".");
            System.out.println("--------------------------------");
        }
             h.tampilData();
             System.out.println("===============================");
    }
}
 

