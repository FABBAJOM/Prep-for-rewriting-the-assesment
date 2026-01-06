package org.example;
// ar sitoj uzduoti reikia naudoti tik viena method?
// if the return of the data type is not specified can i return int as string?
// WHAT DO THEY MEAN BY WRITE A PROGRAM
public class Exercise2 {
    public static String CozaLozaWoza(int lowerBound, int upperBound){
        int count=0;
        for (int i=lowerBound; i<=upperBound; i++) {
            if(i%3==0){
                System.out.print("Coza ");
            } else if (i%5==0) {
                System.out.print("Woza ");
            } else if (i%7==0) {
                System.out.print("CozaLoza ");
            } else if (i%3==0 && i%5==0) {
                System.out.print("CozaLoza ");
            } else {
                System.out.print(i+" ");
            }
            count=count+1;
            if (count%11==0) {
                System.out.println();
            }
        }
        return "string";
    }
    public static void main(String[] args) {
        System.out.println(CozaLozaWoza(1, 110));

    }
}
