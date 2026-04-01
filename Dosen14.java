public class Dosen14 {

    public String kode;
    public String nama;
    public boolean jenisKelamin;
    public int umur;

    Dosen14(String kd, String name, boolean jk, int age){
        kode = kd;
        nama = name;
        jenisKelamin= jk;
        umur = age;
    }

    String getJenisKelamin(){
        return jenisKelamin ? "Laki-laki" : "Perempuan";
    }

    void tampil(){
        System.out.println("Nama : "+nama);
        System.out.println("Kode : "+kode);
        System.out.println("Jenis Kelamin : "+getJenisKelamin());
        System.out.println("Umur : "+umur);
    }
}