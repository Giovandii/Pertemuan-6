public class DataDosen14 {

    Dosen14 listDosen14[] = new Dosen14[10];
    int idx;

    void tambahDosen(Dosen14 m){
        if (idx < listDosen14.length) {
        listDosen14[idx] = m;
        idx++; 
        } else {
        System.out.println("Data penuh");
        }
    }
    
    void tampil(){
        for(int i=0; i<listDosen14.length; i++){
            if (listDosen14[i] != null) {
                listDosen14[i].tampil();
                System.out.println("");
            }
        }
    }
    void bubbleSort(){
        for (int i=0; i<listDosen14.length-1; i++){
            for (int j=1; j<listDosen14.length-i; j++){

                if (listDosen14[j]!= null && listDosen14[j-1] != null && listDosen14[j].umur < listDosen14[j-1].umur) {
                    Dosen14 temp = listDosen14[j];
                    listDosen14[j] = listDosen14[j-1];
                    listDosen14 [j-1] = temp; 
                }
            }
        }
    }
    void selectionSort(){
        for(int i =0; i<listDosen14.length-1; i++){
            if (listDosen14[i] == null) {
                continue;
            }
            int Min =i;

            for (int j=i+1; j<listDosen14.length -i; j++){
                if (listDosen14[j] != null && listDosen14[Min] != null && listDosen14[j].umur > listDosen14[Min].umur  ) {
                    Min = j;
                }
            }
            if(listDosen14[i] != null){
                Dosen14 temp = listDosen14[Min];
                listDosen14[Min] = listDosen14[i];
                listDosen14[i] = temp;
            }
        }
    }
    void insertionsort(){
        for (int i =0; i<listDosen14.length; i++){
            if (listDosen14[i] == null) {
                continue;
            }
            Dosen14 temp = listDosen14[i];
            int j =i;

            while (j > 0 && listDosen14[j-1] != null && listDosen14[j-1].umur < temp.umur) {
                listDosen14[j] = listDosen14[j-1];
                j--;
            }
            listDosen14[j] = temp;
        }
    }
}