package ex;

public class ex1 {
        public static void main(String[] args) {
            int height = 11;
            int width = 23;
            int i;
            int j;
            int z;

            for (i = 1; i <= height; i++) {
                System.out.print("строка " + i + ": ");
                z = 0;
                for (j = 0; j < width; j++) {
                    System.out.print("+");
                    z = z + 1;
                }
                System.out.println(" символов: " + z);
            }
        }
    }
