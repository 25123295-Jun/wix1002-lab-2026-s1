package WIX1002;

public class L6Q1 {
    public static void main(String[] args){
        for(int i=0;i<=20;i++){
            System.out.print(Tri(i) + (i < 20 ? ", " : "\n"));
        }
    }
    public static int Tri(int n) {
        return n * (n + 1) / 2;
    }
}
