package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiri2 {
    public static void main(String[] args) {
        ArrayList<Integer> angka = new ArrayList<>();
        angka.add(80);
        angka.add(90);
        angka.add(45);
        angka.add(19);
        angka.add(5);
        
        int max = angka.get(0);
        for (int a : angka){
            if (a > max) {
                max = a;
            }
        }
        System.out.println("Nilai Terbesar : "+ max);
    }
    
}
