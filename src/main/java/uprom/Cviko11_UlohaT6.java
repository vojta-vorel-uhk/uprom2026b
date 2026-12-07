package uprom;

import java.util.Arrays;

public class Cviko11_UlohaT6 {
    public static void main(String[] args) {
    }

    public static int[] swap(int[] p, int a, int b) {
        if (a < 0 || a >= p.length || b < 0 || b >= p.length)
            return null;
        int[] result = new int[p.length];
        for (int i = 0; i < p.length; i++) {
            result[i] = p[i];
        }
        Cviko11_UlohaT5.swap(result, a, b);
        return result;
    }

}
