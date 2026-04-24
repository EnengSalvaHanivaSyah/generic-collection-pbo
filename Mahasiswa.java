package genericcollection;

public class Mahasiswa<T, U, V> {
    private T nim;
    private U name;
    private V clas;

    // Getter dan Setter untuk NIM
    public T getNim() {
        return nim;
    }

    public void setNim(T nim) {
        this.nim = nim;
    }

    // Getter dan Setter untuk Name
    public U getName() {
        return name;
    }

    public void setName(U name) {
        this.name = name;
    }

    // Getter dan Setter untuk Clas
    public V getClas() {
        return clas;
    }

    public void setClas(V clas) {
        this.clas = clas;
    }
}
