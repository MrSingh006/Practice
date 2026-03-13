package org.example.leetcodePractice;

public class Modulus {
    public static void main(String[] args) {
        for(int i =1 ; i<=10; i++)
        {
            System.out.println("Mod of "+i+" positive = "+i%4);
            System.out.println("Mod of -"+i+" negative = "+((-i)%4));
        }
        System.out.println("-----------------------------------------break----------------------");
        for(int i = -6;i>=-1;i--)
        {
            System.out.println(i);
        }
    }
}
