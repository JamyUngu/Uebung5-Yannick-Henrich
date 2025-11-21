public class H3_main {
    public static void main(String[] args){
        int [] [] einheit = {{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1}, new int[15]};

        int input = 6279;
        int rest = input;

        for(int i = 0; i < einheit[0].length; i++){
            int wert = einheit[0] [i];
            int anzahl = rest / wert;
            einheit[1] [i] = anzahl;
            rest %= wert; // ist gleich rest = rest % wert;
        }
        System.out.println("Bei dem Betrag von " + input + " Cent, ist die Ideale verteilung mit minimal vielen elementen:");
        for (int i = 0; i < einheit[0].length; i++){
            if(einheit[1][i] > 0){
                System.out.println(einheit[1][i] + " mal " + einheit[0][i] + " Cent");
            }
        }
    }

}
