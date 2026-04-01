import java.util.Scanner;

public class MahasiswaDemo14 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MahasiswaBerprestasi14 data = new MahasiswaBerprestasi14();

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();
        sc.nextLine(); // buang enter

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nData Mahasiswa ke-" + (i+1));

            System.out.print("NIM   : ");
            String nim = sc.nextLine();

            System.out.print("Nama  : ");
            String nama = sc.nextLine();

            System.out.print("Kelas : ");
            String kelas = sc.nextLine();

            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine(); // buang enter

            Mahasiswa14 m = new Mahasiswa14(nim, nama, kelas, ipk);
            data.tambah(m);
        }

        // tampil sebelum sorting
        System.out.println("\n=== Data Sebelum Sorting ===");
        data.tampil();

        // sorting
        data.bubbleSort();

        // tampil setelah sorting
        System.out.println("\n=== Data Setelah Sorting Bubblesort (DSC) ===");
        data.tampil();

        System.out.println("=== Data Setelah Sorting Selectionsort (ASC) ===");
        data.selectionSort();
        data.tampil();

        System.out.println("=== Data Setelah Sorting Insertionsort (DSC) ===");
        data.insertionSort();
        data.tampil();
    }
}