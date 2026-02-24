package com.programs;

import java.sql.Array;

public class ReverseArray {

    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};
        reverseArray(a);
        getMaximum(a);
        getMinimum(a);
    }

    private static void getMinimum(int[] a) {
        int min = a[0];
        for(int i=1;i<a.length;i++){
            if(min > a[i]){
                min = a[i];
            }
        }
        System.out.println("Minimum Number: "+min);
    }

    private static void getMaximum(int[] a) {
        int max = a[0];
        for(int i=1;i<a.length;i++){
            if(max < a[i]){
                max = a[i];
            }
        }
        System.out.println("Maximum Number: "+max);
    }

    private static void reverseArray(int[] a){
        int rev[] = new int[a.length];
        for(int i=0;i<a.length;i++){
            rev[i] = a[a.length-i-1];
        }
        // Print reversed array
        System.out.print("Reversed Array: ");
        for (int i : rev) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
