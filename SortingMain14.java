public class SortingMain14 {

    public static void main(String[] args) {
        
        int a[] ={20, 10, 2, 7, 12};
        int b[] = {30, 20, 2, 8, 14};
        int c[] = {40, 10, 4, 9, 3};

        Sorting14 dataUrut1 = new Sorting14(a, a.length);
        Sorting14 dataUrut2 = new Sorting14(b, b.length);
        Sorting14 dataUrut3 = new Sorting14(c, c.length);

        System.out.println("Data Awal 1");
        dataUrut1.tampil();
        dataUrut1.bubblesort();
        System.out.println("Data yang sudah diurutkan Bubble Sort (ASC) ");
        dataUrut1.tampil();

        System.out.println("Data Awal 2");
        dataUrut2.tampil();
        dataUrut2.SelectionSort();
        System.out.println("Data yang sudah diurutkan Selection Sort (ASC) ");
        dataUrut2.tampil();

        System.out.println("Data Awal 3");
        dataUrut3.tampil();
        dataUrut3.InsertionSort();
        System.out.println("Data yang sudah diurutkan Insertion Sort (ASC) ");
        dataUrut3.tampil();
    }
}