public class MataKuliah {
    private String kode;
    private String namaMatkul;
    private int sks;

    public MataKuliah(String kode, String namaMatkul, int sks) {
        setKode(kode);
        setNamaMatkul(namaMatkul);
        setSks(sks);
    }
    // Kode
    public String getKode(){
        return kode;
    }
    public void setKode(String kode) {
        if (kode == null || !kode.startsWith("MK")) {
            System.out.println("Error : Kode matakuliah harus diawali 'MK'");
            return;            
        }
        this.kode = kode;
    }
    // Nama Mata Kuliah
    public String getNamaMatKul(){
        return namaMatkul;
    }
    public void setNamaMatkul(String namaMatkul) {
        if (namaMatkul == null || namaMatkul.trim().isEmpty()) {
            System.out.println("Error : Nama Mata Kuliah tidak boleh koseng");
            return;            
        }
        this.namaMatkul = namaMatkul;
    }
    // SKS
    public int getSks() {
        return sks;
    }
    public void setSks(int sks) {
        if (sks < 1 || sks > 4) {
            System.out.println("Error : SKS harus antara 1 - 4");
            return;
        }
        this.sks = sks;
    }
    public void tampilkanInfo() {
        System.out.println("=== Mata Kuliah ===");
        System.out.println("Kode\t:" + kode);
        System.out.println("Nama\t:" + namaMatkul);
        System.out.println("SKS\t:" + sks);
    }
}