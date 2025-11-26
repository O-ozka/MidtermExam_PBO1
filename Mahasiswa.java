class Mahasiswa extends User{
    private String nim;
    private String jurusan;
    private double ipk; 

    public Mahasiswa(String nama, String email, String alamat, String noHP, String nim, String jurusan, double ipk){
        super(nama, email, alamat, noHP);
        setNim(nim);
        setJurusan(jurusan);
        setIpk(ipk);
    }
    // NIM
    public String getNim() {
        return nim;
    }
    public void setNim(String nim) {

        // Huruf pertama harus M
        if (nim == null || !nim.startsWith("M")) {
            System.out.println("Error: NIM harus diawali huruf 'M'");
            return;            
        }
        // Cek sisanya angka semua
        String angka = nim.substring(1);
        if (!angka.matches("[0-9]+")) {
            System.out.println("Error: Stelah huruf 'M' harus angka semua");
            return;
        }
        this.nim = nim;
    }

    // JURUSAN
    public String getJurusan() {
        return jurusan;
    }
    public void setJurusan(String jurusan) {
        if (jurusan == null || jurusan.trim().isEmpty()) {
            System.out.println("Error: Jurusan tidak boleh kosong");
            return;
        }
        this.jurusan = jurusan;
    }

    //IPK 
    public double getIpk() {
        return ipk;
    }
    public void setIpk(double ipk) {
        if (ipk < 0.0 || ipk > 4.0) {
            System.out.println("Error: IPK harus berada di antara 0.00 - 4.00");
            return;
        }
        this.ipk = ipk;
    }
    public void ambilMataKuliah(MataKuliah mk) {
        System.out.println("Mahasiswa " + getNama() + " mengambil mata kuliah " + mk.getNamaMatKul());
    }
    // override
    @Override
    public void tampilkanInfo(){
        System.out.println("=== Data Mahasiswa ===");
        System.out.println("NIM\t:" + nim);
        System.out.println("Jurusan\t:" + jurusan);
        System.out.println("IPK\t:" + ipk);
        super.tampilkanInfo();

    }
}
