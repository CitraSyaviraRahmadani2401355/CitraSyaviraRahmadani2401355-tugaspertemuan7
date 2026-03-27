import java.util.Scanner;

// --- BAGIAN PROSES (CLASS ENCAPSULATION) ---
class Mahasiswa {
    // Atribut dibuat private agar aman (Encapsulation)
    private String nama;
    private String nim;
    private String prodi;
    private int angkatan;

    // Setter menggunakan 'this' untuk merujuk ke atribut class (Sesuai isi PPT)
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public void setAngkatan(int angkatan) {
        this.angkatan = angkatan;
    }

    // Getter untuk mengambil/membaca data
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public String getProdi() {
        return prodi;
    }

    public int getAngkatan() {
        return angkatan;
    }
}

// --- BAGIAN INPUT & OUTPUT (MAIN CLASS) ---
public class enkasulapsi1 {
    public static void main(String[] args) {
        // Inisialisasi Scanner untuk Input
        Scanner input = new Scanner(System.in);
        
        // Membuat objek Mahasiswa
        Mahasiswa mhs = new Mahasiswa();

        System.out.println("----- INPUT DATA (NIM GANJIL) -----");
        
        System.out.print("Masukkan Nama     : ");
        String inputNama = input.nextLine();
        mhs.setNama(inputNama); // Mengirim data ke setter

        System.out.print("Masukkan NIM      : ");
        String inputNim = input.nextLine();
        mhs.setNim(inputNim);

        System.out.print("Masukkan Prodi    : ");
        String inputProdi = input.nextLine();
        mhs.setProdi(inputProdi);

        System.out.print("Masukkan Angkatan : ");
        int inputAngkatan = input.nextInt();
        mhs.setAngkatan(inputAngkatan);

        // Menampilkan Output menggunakan Getter
        System.out.println("\n----- OUTPUT DATA MAHASISWA -----");
        System.out.println("Nama Mahasiswa : " + mhs.getNama());
        System.out.println("NIM            : " + mhs.getNim());
        System.out.println("Program Studi  : " + mhs.getProdi());
        System.out.println("Angkatan       : " + mhs.getAngkatan());
        
        input.close();
    }
}