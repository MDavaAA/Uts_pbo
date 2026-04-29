package Penerbit;

public class Penerbit {
    public int id;
    public String namaPenerbit;
    public String alamatPenerbit;

    public Penerbit(int id, String namaPenerbit, String alamatPenerbit) {
        this.id = id;
        this.namaPenerbit = namaPenerbit;
        this.alamatPenerbit = alamatPenerbit;
    }

    public void index() {
        System.out.println("SQL: SELECT * FROM penerbit;");
    }

    public void create() {}

    public void store() {
        System.out.println("SQL: INSERT INTO penerbit (id, nama_penerbit, alamat_penerbit) VALUES (" + id + ", '" + namaPenerbit + "', '" + alamatPenerbit + "');");
    }

    public void edit() {}

    public void update() {
        System.out.println("SQL: UPDATE penerbit SET nama_penerbit = '" + namaPenerbit + "', alamat_penerbit = '" + alamatPenerbit + "' WHERE id = " + id + ";");
    }

    public void destroy() {
        System.out.println("SQL: DELETE FROM penerbit WHERE id = " + id + ";");
    }
}