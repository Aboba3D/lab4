package timus;

import java.util.Scanner;

public class timus1264 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int m = in.nextInt();

        int numberOfm = m+1;

        int result = n* numberOfm;

        System.out.println(result);
    }
}
