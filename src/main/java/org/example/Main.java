package org.example;

public class Main {
    public static double SumAverageRunningInt(int lowerBound, int upperBound) {
        int sum=0;
        for(int i=lowerBound; i<=upperBound; i++){
            sum=sum+i;
        }
        System.out.println(sum);

        double avg = (double) sum /upperBound;
        return avg;
    }
    public static void main(String[] args) {
        System.out.println(SumAverageRunningInt(1, 100));
    }
}