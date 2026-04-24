package genericcollection;

import java.util.ArrayList;
import java.util.ArrayDeque;

public class TugasCollection {
    public static void main(String[] args) {
        // 1. Menggunakan ArrayList (menyimpan data secara berurutan)
        System.out.println("--- Contoh ArrayList ---");
        ArrayList<String> daftarNama = new ArrayList<String>();
        daftarNama.add("Rudi");
        daftarNama.add("Rendi");
        
        for(String nama : daftarNama){
            System.out.println("Nama: " + nama);
        }

        // 2. Menggunakan ArrayDeque (struktur data yang bisa masuk/keluar dari dua ujung)
        System.out.println("\n--- Contoh ArrayDeque ---");
        ArrayDeque<Integer> antrian = new ArrayDeque<Integer>();
        antrian.add(10); // Menambah di akhir
        antrian.add(20);
        antrian.push(5); // Menambah di awal (seperti Stack)
        
        System.out.println("Elemen pertama diambil dan dihapus: " + antrian.poll()); 
        
        System.out.println("Sisa antrian:");
        for(Integer angka : antrian){
            System.out.println("Angka: " + angka);
        }
    }
}
