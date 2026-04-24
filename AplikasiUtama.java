import java.util.ArrayList;

// --- Bagian 1: Package & Interface ---
interface Aktivitas {
    void deskripsiPekerjaan();
}

// --- Bagian 2: Abstract Class & Encapsulation ---
// Variabel dienkapsulasi menggunakan modifier private dan diakses melalui getter/setter
abstract class Manusia {
    private String nama;

    public Manusia(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Metode abstrak yang harus diimplementasikan oleh subclass
    public abstract void info();
}

// --- Bagian 3: Class & Object, Inheritance, Polimorfisme ---
// Class Karyawan mewarisi (Inheritance) class Manusia dan mengimplementasi interface Aktivitas
class Karyawan extends Manusia implements Aktivitas {
    private String jabatan;

    public Karyawan(String nama, String jabatan) {
        super(nama);
        this.jabatan = jabatan;
    }

    // Polimorfisme (Overriding metode dari superclass)
    @Override
    public void info() {
        System.out.println("Karyawan - Nama: " + getNama() + ", Jabatan: " + jabatan);
    }

    // Implementasi metode dari interface
    @Override
    public void deskripsiPekerjaan() {
        System.out.println(getNama() + " sedang bekerja sebagai " + jabatan + ".");
    }
}

// --- Bagian 4: Generic & Collection ---
// Class generic yang bisa menerima tipe data apa saja (<T>)
class PengelolaData<T> {
    // Menggunakan ArrayList (Collection) untuk menampung data
    private ArrayList<T> daftarData = new ArrayList<T>();

    public void tambahData(T data) {
        daftarData.add(data);
    }

    public void tampilkanSemua() {
        for (T data : daftarData) {
            // Mengecek apakah tipe datanya adalah Manusia untuk memanggil polimorfisme
            if (data instanceof Manusia) {
                ((Manusia) data).info(); 
            } else {
                System.out.println(data.toString());
            }
        }
    }
}

// --- Bagian 5: Main Class (Implementasi Program) ---
public class AplikasiUtama {
    public static void main(String[] args) {
        System.out.println("=== IMPLEMENTASI KONSEP PBO ===");
        
        // Pembuatan Object & penggunaan Class Generic dengan Collection
        PengelolaData<Karyawan> dataKaryawan = new PengelolaData<Karyawan>();

        Karyawan k1 = new Karyawan("Budi Santoso", "Manager IT");
        Karyawan k2 = new Karyawan("Andi Setiawan", "Programmer");

        dataKaryawan.tambahData(k1);
        dataKaryawan.tambahData(k2);

        System.out.println("\n--- Menampilkan Data Collection ---");
        dataKaryawan.tampilkanSemua();

        System.out.println("\n--- Menampilkan Aktivitas (Interface) ---");
        k1.deskripsiPekerjaan();
        k2.deskripsiPekerjaan();
    }
}