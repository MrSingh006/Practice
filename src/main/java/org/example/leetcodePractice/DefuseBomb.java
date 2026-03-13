package org.example.leetcodePractice;

import java.util.Arrays;

public class DefuseBomb {
    public static void main(String[] args) {
        int[] code = {5, 7, 1, 4};
        int k = 3;
        System.out.println(Arrays.toString(decrypt(code, k)));
    }

    public static int[] decrypt(int[] code, int k) {
        if (k == 0) {
            return new int[code.length];
        }

        int window = 0;
        int[] ans = new int[code.length];

        if (k > 0) {
            for (int i = 1; i <= k; i++) {
                window += code[i % code.length];
            }

            for (int i = 0; i < code.length; i++) {
                ans[i] = window;
                window -= code[(i + 1) % code.length];
                window += code[(i + 1 + k) % code.length];
            }
        } else if (k < 0) {
            for (int i = k; i < 0; i++) {
                window += code[(code.length + i) % code.length];
                // System.out.println("First : " + (code.length + i) % code.length);
            }
            // System.out.println("In loop : ");
            for (int i = 0; i < code.length; i++) {
                ans[i] = window;
                window -= code[(code.length + i + k) % code.length];
                window += code[i % code.length];
                // System.out.println("Minus :" + (code.length + i + k) % code.length + " Plus : " + i % code.length);
            }
        }

        return ans;
    }
}
