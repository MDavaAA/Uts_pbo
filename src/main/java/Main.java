
import Penerbit.Penerbit;

public class Main {
    public static void main(String[] args) {
        // Membuat Object User
        User userBaru = new User(1, "dava@email.com", "rahasia123");
        System.out.println("--- Operasi Tabel User ---");
        userBaru.index();
        userBaru.store();
        userBaru.update();
        userBaru.destroy();
        System.out.println();

        // Membuat Object Penerbit
        Penerbit penerbitBaru = new Penerbit(10, "Erlangga", "Jakarta");
        System.out.println("--- Operasi Tabel Penerbit ---");
        penerbitBaru.index();
        penerbitBaru.store();
        penerbitBaru.update();
        penerbitBaru.destroy();
        System.out.println();

        // Membuat Object Buku (Menggunakan object penerbitBaru di atas)
        Buku bukuBaru = new Buku(101, "Pemrograman Java", "James Gosling", 2024, penerbitBaru);
        System.out.println("--- Operasi Tabel Buku ---");
        bukuBaru.index();
        bukuBaru.store();
        bukuBaru.update();
        bukuBaru.destroy();
    }
}