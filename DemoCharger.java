public class DemoCharger {
    public static void main(String[] args) {
        // Daftar merek perangkat
        String[] perangkat = {"Samsung", "iPhone", "Xiaomi"};

        // Membuat objek Charger
        Charger c1 = new Charger(perangkat, 25, "USB-C");
        Charger c2 = new Charger(perangkat, 24, "USB-micro");
        // Menampilkan info awal
        c1.tampilkanInfo();
        c2.tampilkanInfo();

        // Menghubungkan ke perangkat
        c1.hubungkan(1); // iPhone
        c2.hubungkan(2); // xiaomi
        c1.isiDaya();
        c2.isiDaya();

        // Melepaskan
        c1.hubungkan(1);
        c2.lepaskan(2);

        // Coba isi daya setelah dilepas
        c1.isiDaya();
        c2.isiDaya();

        // Info akhir
        c1.tampilkanInfo();
        c2.tampilkanInfo();
    }
}
