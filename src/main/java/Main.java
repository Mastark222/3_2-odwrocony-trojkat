public class Main {
    public static void main(String[] args) {

        int h = 5; // wysokość

        for (int i = 1; i <= h; i++) {
            // spacje — odbicie lustrzane
            for (int s = 0; s < h - i; s++) {
                System.out.print("  ");
            }
            // gwiazdki
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}