import java.util.Arrays;
public class H2_main {
    public static void main(String[] args){
        int n = 48889;
        int digits = 0;
        int [] a = new int[9];
        int speicher = n;
        int Stelle = a.length - 1;

        if(speicher == 0){
            digits = 1;
        }
        else if(Stelle >= 0 && speicher != 0){
            while(speicher > 0){
                a[Stelle] = speicher % 10;
                Stelle--;
                digits++;
                speicher /= 10; // ist das gleiche wie n = n / 10;
            }
        }
        else{
            System.out.println("a ist voll");
        }
        System.out.println(n);
        System.out.println(Arrays.toString(a));
        System.out.println(digits);
    }
}
