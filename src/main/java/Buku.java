
import Penerbit.Penerbit;

public class Buku {
    public int id;
    public String judul;
    public String penulis;
    public int tahun;
    public Penerbit penerbit;

    public Buku(int id, String judul, String penulis, int tahun, Penerbit penerbit) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.penerbit = penerbit;
    }

    public void index() {
        System.out.println("SQL: SELECT * FROM buku;");
    }

    public void create() {}

    public void store() {
        System.out.println("SQL: INSERT INTO buku (id, judul, penulis, tahun, id_penerbit) VALUES (" + id + ", '" + judul + "', '" + penulis + "', " + tahun + ", " + penerbit.id + ");");
    }

    public void edit() {}

    public void update() {
        System.out.println("SQL: UPDATE buku SET judul = '" + judul + "', penulis = '" + penulis + "', tahun = " + tahun + ", id_penerbit = " + penerbit.id + " WHERE id = " + id + ";");
    }

    public void destroy() {
        System.out.println("SQL: DELETE FROM buku WHERE id = " + id + ";");
    }
}