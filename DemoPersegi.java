public class DemoPersegi {
    public static void main(String[] args) {
        // Membuat objek persegi panjang
        PersegiPanjang p1 = new PersegiPanjang(10, 5);

        // Menampilkan data persegi
        p1.displayInfo();

        // Menampilkan luas dan keliling
        System.out.println("Luas     : " + p1.getLuas());
        System.out.println("Keliling : " + p1.getKeliling());
    }
}
