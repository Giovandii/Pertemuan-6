import java.util.Scanner;

public class DosenMain14 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DataDosen14 data = new DataDosen14();

        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = sc.nextInt();
        sc.nextLine(); // buang enter

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nData Dosen ke-" + (i+1));

            System.out.print("Kode : ");
            String kode = sc.nextLine();

            System.out.print("Nama : ");
            String nama = sc.nextLine();

            String jk;
            boolean jenisKelamin = false;
            boolean valid = false;

            while (!valid) {
                System.out.print("Jenis Kelamin (L/P): ");
                jk = sc.nextLine();

                if (jk.equalsIgnoreCase("L")) {
                    jenisKelamin = true;
                    valid = true;
                } else if (jk.equalsIgnoreCase("P")) {
                    jenisKelamin = false;
                    valid = true;
                } else {
                    System.out.println("Input hanya L atau P!");
                }
            }

            System.out.print("Umur : ");
            int umur = sc.nextInt();
            sc.nextLine();

            // buat object
            Dosen14 d = new Dosen14(kode, nama, jenisKelamin, umur);

            // simpan ke array
            data.tambahDosen(d);
        }

        // tampilkan hasil
        System.out.println("\n=== DATA DOSEN ===");
        for (int i = 0; i < data.idx; i++){
            data.listDosen14[i].tampil();
            System.out.println("----------------------");
        }

        System.out.println("\n=== Data Setelah Sorting Bubblesort (ASC) ===");
        data.bubbleSort();
        data.tampil();

        System.out.println("\n=== Data Setelah Sorting Selectionsort (DSC) ===");
        data.selectionSort();
        data.tampil();

        System.out.println("\n=== Data Setelah Sorting Insertionsort (DSC) ===");
        data.insertionsort();
        data.tampil();
    }
}