public class Main {
    public static void main(String[] args) {

        int h = 5; 

        for (int i = 1; i <= h; i++) {
            for (int s = 0; s < h - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
