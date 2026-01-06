package org.example;
// ar mes mokinomes kai padaryti set precison???????
public class Exercise3 {
    public static String CountVowelsDigits(String str) {
        String vowels = "aeiouAEIOU";
        String Integers = "123456789";
        int sumVowels = 0;
        int sumIntegers =0;
        for (int i=0; i<str.length(); i++) {
            for (int p = 0; p < vowels.length(); p++) {
                if (str.charAt(i) == vowels.charAt(p)) {sumVowels=sumVowels+1;}
            }
            for (int p = 0; p < Integers.length(); p++) {
                if (str.charAt(i) == Integers.charAt(p)) {sumIntegers=sumIntegers+1;}
            }
        }
        double vowelAvg = (double) sumVowels /str.length()*100;
        double integersAvg = (double) sumIntegers /str.length()*100;


        System.out.println(str);
        System.out.println("Number of vowels: " + sumVowels + " (" + String.format("%.2f", vowelAvg) + ")");
        return "Number of digits: " + sumIntegers + " (" + String.format("%.2f", integersAvg) + ")";
    }

    public static void main(String[] args) {
        System.out.println(CountVowelsDigits("Testing12345"));
    }
}
