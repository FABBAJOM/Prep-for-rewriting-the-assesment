package org.example;
// paklaust kaip uizpildyti array su main method
public class Exercise4 {
    public static void main(String[] args){
        int [] org = {1, 2, 3, 4, 5};
        System.out.print("Original array: ");
        for (int j : org) {
            System.out.print(j + " ");
        }
        System.out.println();
        System.out.print("Rotated array: ");
        for (int i = org.length-(org.length)/2; i<org.length; i++){
            System.out.print(org[i]+" ");
        }
        for (int i =0 ; i<org.length-(org.length)/2; i++){
            System.out.print(org[i]+" ");
        }
    }
}
