package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        ArrayList<String> daftar = new ArrayList<>();
        daftar.add("susu");
        daftar.add("mie");
        daftar.add("bawang");
        daftar.add("kopi");
        
        daftar.remove(1);
        System.out.println("Daftar Belanja : "+ daftar);
        System.out.println("Jumlah item : "+ daftar.size());
    }
    
}
