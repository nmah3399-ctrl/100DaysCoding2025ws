import java.util.Scanner;

public class Day85 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka: ");
        int angka = n.nextInt();
        
        int[] b = new int[angka];
        for(int i = 0; i < b.length; i++){
            System.out.print("Masukkan angka ke-" + (i + 1) + " : ");
            b[i] = n.nextInt();
        }
        int min = b[0];
        for (int i = 1; i < angka; i++){
        if(b[i] < min){
            min = b[i];
          }
        }
        System.out.println("nilai minimum = "+ min);   
    }  
}
