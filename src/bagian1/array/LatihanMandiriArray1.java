package bagian1.array;

public class LatihanMandiriArray1 {
    public static void main(String[] args) {
        double[]suhuHarian = {30.5, 24, 25.5, 20, 19, 27};
        double max = suhuHarian[0], min = suhuHarian[0];
        for (double s : suhuHarian){
            if (s>max)max=s;
            if (s<min)min=s;
        }
        
        System.out.println("Tinggi :"+ max);
        System.out.println("Terendah :"+ min);
    }
    
}
