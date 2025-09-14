public class DemoMahasiswa {
    public static void main(String[] args) {
        // Instansiasi dua objek Mahasiswa
        Mahasiswa m1 = new Mahasiswa("Andi", 20);
        Mahasiswa m2 = new Mahasiswa("Budi", 21);

        // Tampilkan info awal
        m1.displayInfo();
        m2.displayInfo();

        // Update umur
        m1.updateUmur(22);
        m2.updateUmur(23);

        System.out.println("\nSetelah update umur:");
        m1.displayInfo();
        m2.displayInfo();
    }
}
