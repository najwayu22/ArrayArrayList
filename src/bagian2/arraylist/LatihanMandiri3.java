package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiri3 {
    public static void main(String[] args) {
        ArrayList<String> nama = new ArrayList<>();

        nama.add("Najwa");
        nama.add("Ayu");
        nama.add("Putri");
        nama.add("Ara");
        nama.add("Aulia");
        nama.add("Merli");
        for (String n : nama){
            if (n.startsWith("A")){
                System.out.println("Nama Berawalan A : "+ n);
        }
      }
    }
    
}
