package bagian1.array;

public class LatihanMandiriArray2 {
    public static void main(String[] args) {
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Minggu"};  
        
        for (String day : hari){
            if (day.length()> 5){
                System.out.println(day);
            }
        }
    }
    
}
