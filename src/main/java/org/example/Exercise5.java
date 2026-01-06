package org.example;

public class Exercise5 {
    public static String ceaserCode(String word) {
        //String word = "Testing";
        String word1 ="";
        char[][] alphabet = {
                {'A', 'B', 'c', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'},
                {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'},
                {'d', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'a', 'b', 'c'}
        };
        for (int i =0; i<word.length(); i++){
            for (int p=0; p<alphabet[0].length; p++) {
                if (word.charAt(i)==alphabet[1][p]){
                    word1 += Character.toUpperCase(alphabet[2][p]);
                } else if (word.charAt(i)==alphabet[0][p]){
                    word1 += Character.toUpperCase(alphabet[2][p]);
                }
            }
        }
        return word1;
    }
    public static void main(String[] args) {
        System.out.println(ceaserCode("Testing"));
    }
}

