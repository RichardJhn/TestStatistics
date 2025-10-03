package com.pluralsight;
import java.util.Arrays;

public class TestStatistics {
    public static void main(String[] args){
        int[] testScores = {80, 12, 42, 14, 54, 65, 76, 45, 65, 90};
        int sum = 0;

        for(int i = 0; i < testScores.length; i++){
            sum += testScores[i];


        }

        int average = sum / testScores.length;
        System.out.println("the Average is: " + average);

        Arrays.sort(testScores);
        System.out.println( "The highest score is: " + testScores[9]);
        System.out.println("The lowest score is: " + testScores[0]);
        System.out.println("The median is: " + (testScores[9] - testScores[0]));



    }
}
