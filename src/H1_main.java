import java.util.Arrays;
public class H1_main{
    public static void main(String[] args){
        int [] myArray = {5, 6, 7, 10, 15, 20, 21, 34};
        int j = myArray.length - 1;
        for(int i = 0; i < j; i++){
            int a = myArray[i];
            int b = myArray[j];
            myArray[j] = a;
            myArray[i] = b;
            j--; 
        }
        System.out.println(Arrays.toString(myArray));
    }
}