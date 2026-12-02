package TeamAssignment;

/* Group 5:
 * 1. MANGAMPU SILALAHI - 2902869670
 * 2. RIZKY ABET PANJAITAN - 2902868996
 * 3. MUHAMMAD LARBY EL HADDI - 2902853350
 * 4. DIWAN ZIYAN - 2902868264
 * 5. SYAM CHAIDAYATULLAH - 2902849580
 */

// Atribut Lagu
class Lagu {
    private String judul;
    private String artis;
    private double durasi; // dalam detik

    // Konstruktor
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter dan Setter methods
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public double getDurasi() {
        return durasi;

    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Method untuk menampilkan informasi lagu
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Artis: " + artis);
        System.out.println("Durasi: " + durasi + " detik");
    }

}

// ==========================================
// BAGIAN NOMOR 2 TOLONG TAMMBAHKAN DISINI
// 1. Buat class User (parent class) + method tampilkanAkses()
// 2. Buat class Admin extends User (tambah lagu & lihat daftar lagu)
// 3. Buat class Member extends User (lihat daftar, cari lagu, hitung rata-rata durasi)
// 4. Sesuaikan method main di bawah menggunakan array Lagu[]
// JANGAN LUPA HAPUS KOMENTAR INI SETELAH SELESAI
// ==========================================


public class PlaylistOOP {
    public static void main(String[] args) {
        // Membuat objek Lagu
        Lagu lagu1 = new Lagu("Shape of You", "Ed Sheeran", 233);
        Lagu lagu2 = new Lagu("Blinding Lights", "The Weeknd", 200);

        // Menampilkan informasi lagu
        System.out.println("Informasi Lagu 1:");
        lagu1.tampilkanInfo();
        System.out.println();

        System.out.println("Informasi Lagu 2:");
        lagu2.tampilkanInfo();
    }
}
