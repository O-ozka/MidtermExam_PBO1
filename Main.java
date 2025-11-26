public class Main {
    public static void main(String[] args) {
        User user1 = new User(" ", "0.1.rizka.febrigmail.com", " ", "1311");
        user1.tampilkanInfo();

        System.out.println("\n");
        Mahasiswa mhs1 = new Mahasiswa("Rizka", "0.1.rizka.febri@gmail.com", "Bandung, 40375", "087834321311", "MHS123", " ", 8);
        mhs1.tampilkanInfo();

        System.out.println("\n");
        MataKuliah pbo = new MataKuliah("IF028", " ", 5);
        pbo.tampilkanInfo();
        System.out.println("\t");
        mhs1.ambilMataKuliah(pbo);

        System.out.println("\t");
        Dosen dos = new Dosen("Sabrina", "sabrin@univ-utb.ac.id", "Karawang", "089519559094", "M12", " ");
        dos.tampilkanInfo();
        dos.mengajar(pbo);
    }
}
