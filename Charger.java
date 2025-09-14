public class Charger {
    // Atribut
    String[] merek;
    int dayaOutput;
    String tipePort;
    String status;

    // Constructor
    public Charger(String[] merek, int dayaOutput, String tipePort) {
        this.merek = merek;
        this.dayaOutput = dayaOutput;
        this.tipePort = tipePort;
        this.status = "Terhubung";
    }

    // Method untuk menghubungkan charger
    public void hubungkan(int index) {
        if (index >= 0 && index < merek.length) {
            status = "Terhubung ke " + merek[index];
            System.out.println("Charger dihubungkan ke " + merek[index]);
        } else {
            System.out.println("Index tidak valid.");
        }
    }

    // Method untuk melepaskan charger
    public void lepaskan(int index) {
        if (status.contains(merek[index])) {
            status = "Tidak Terhubung";
            System.out.println("Charger dilepaskan dari " + merek[index]);
        } else {
            System.out.println("Charger tidak sedang terhubung ke perangkat tersebut.");
        }
    }

    // Method untuk mengisi daya
    public void isiDaya() {
        if (!status.equals("Tidak Terhubung")) {
            System.out.println("Mengisi daya perangkat... (Output: " + dayaOutput + "W)");
        } else {
            System.out.println("Tidak ada perangkat yang terhubung.");
        }
    }

    // Method untuk menampilkan informasi charger
    public void tampilkanInfo() {
        System.out.println("=== INFO CHARGER ===");
        System.out.println("Merek yang tersedia: ");
        for (String m : merek) {
            System.out.println("- " + m);
        }
        System.out.println("Daya Output : " + dayaOutput + "W");
        System.out.println("Tipe Port   : " + tipePort);
        System.out.println("Status      : " + status);
        System.out.println("====================");
    }
}
