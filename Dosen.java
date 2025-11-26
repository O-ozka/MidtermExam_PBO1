public class Dosen extends User{
    private String nidn;
    private String mataKuliahAjar;

    public Dosen(String nama, String email, String alamat, String noHP, String nidn, String mataKuliahAjar){
        super(nama, email, alamat, noHP);
        setNidn(nidn);
        setMataKuliahAjar(mataKuliahAjar);
    }
    // NIDN
    public String getNidn(){
        return nidn;
    }
    public void setNidn(String nidn){
        if (nidn == null || !nidn.startsWith("D")) {
            System.out.println("Error : NIDN harus diawali huruf 'D'");
            return;
        }
        this.nidn = nidn;
    }

    // Mata Kuliah Ajar
    public String getMataKuliahAjar(){
        return mataKuliahAjar;
    }
    public void setMataKuliahAjar(String mk) {
        if (mk == null || mk.trim().isEmpty()) {
            System.out.println("Error : Mata Kuliah ajar tidak boleh kosong");
            return;
        }
        this.mataKuliahAjar = mk;
    }
    // Methode Mengajar
    public void mengajar(MataKuliah mk){
        System.out.println("Dosen " + getNama() + " sedang mengajar mata kuliah " + mk.getNamaMatKul());
    }
    //override 
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Info DOSEN ===");
        System.out.println("NIDN\t: " + nidn);
        System.out.println("Mata Kuliah Ajar\t: " + mataKuliahAjar);
        super.tampilkanInfo();
    }

    
}
