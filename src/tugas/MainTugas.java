// Nama : Najwa Ayu Hafidzah
// NPM  : 2410010358

package tugas;

public class MainTugas {
        public static void main(String[] args) {

        // Array mata kuliah
        String[] matkul = {
            "Pemrograman Berbasis Objek",
            "Pemrograman Terstruktur",
            "Sistem Basis Data"
        };

        System.out.println("=== DAFTAR MATA KULIAH ===");
        for (String m : matkul) {
            System.out.println("- " + m);
        }

        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(
                new Mahasiswa("Najwa", "2410010358", 85));
        kelas.tambahMahasiswa(
                new Mahasiswa("Ayu", "2410010022", 95));
        kelas.tambahMahasiswa(
                new Mahasiswa("Putri", "2410010255", 55));
        kelas.tambahMahasiswa(
                new Mahasiswa("Merliyana", "241001004", 90));
        kelas.tambahMahasiswa(
                new Mahasiswa("Ara", "2410010599", 65));

        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata Nilai : "
                + kelas.hitungRataRata());

        System.out.println("Jumlah Lulus : "
                + kelas.jumlahLulus());

        System.out.println();

        System.out.println("Menambah mahasiswa baru...");

        kelas.tambahMahasiswa(
                new Mahasiswa("Nadya", "241001006", 30));
        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Jumlah Data Terbaru : "
                + kelas.jumlahMahasiswa());
    }
    
}
