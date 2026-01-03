public class Pattern6 {
    public static void generatePyramid(int level) {
        for (int i = 1; i <= level; i++) {
            for (int j = 1; j <= level - i; j++) System.out.print("   ");
            for (int j = 1; j <= i; j++) System.out.print(" " + j + " ");
            for (int j = i - 1; j >= 1; j--) System.out.print(" " + j + " ");
            System.out.println();
        }
    }
    public static void main(String args[]) {
        java.util.Scanner input=new java.util.Scanner(System.in);
        generatePyramid(input.nextInt());
        input.close();
    }
}