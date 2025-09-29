/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10452402prog6112test;
import java.util.Scanner;
/**
 *
 * @author sohan
 * 
 * 
 * Student Number: ST10452402 
 * Name and Surname: Sohan Seeth 
 * Module: PROG6112  
 * Module Code: Programming 1B  
 * Assessment Type: Test  
 * Lecturer Name: Ms. Dharshanee Moodley 
 */
public class ST10452402PROG6112TEST {
    public static void main(String[] args) {
        
        //Question 1
        Scanner sc = new Scanner(System.in);

        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        int[][] runs = new int[stadiums.length][batsmen.length];

        System.out.println("----------------------------------------------------");
        System.out.println("SA Cricket Application");
        System.out.println("----------------------------------------------------");

        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                System.out.print("Enter the number runs scored by " + batsmen[j] +
                                 " at " + stadiums[i] + ": ");
                runs[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("Runs Scored Report");
        System.out.println("----------------------------------------------------");

        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("\n" + stadiums[i] + ":");
            for (int j = 0; j < batsmen.length; j++) {
                System.out.println("  " + batsmen[j] + " : " + runs[i][j] + " runs");
            }
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("Total Runs at Stadium");
        System.out.println("----------------------------------------------------");

        int highestRuns = 0;
        String topStadium = "";

        for (int i = 0; i < stadiums.length; i++) {
            int sum = 0;
            for (int j = 0; j < batsmen.length; j++) {
                sum += runs[i][j];
            }
            System.out.println(stadiums[i] + " : " + sum + " runs");

            if (sum > highestRuns) {
                highestRuns = sum;
                topStadium = stadiums[i];
            }
        }

        System.out.println("\nStadium with the most runs: " + topStadium);
        
        
        
        //**********************************************************************
        //Question 2
        sc.nextLine();

        System.out.print("\nEnter the cricket name: ");
        String singleBatsman = sc.nextLine();

        System.out.print("Enter the stadium name: ");
        String singleStadium = sc.nextLine();

        System.out.print("Enter total runs scored by " + singleBatsman +
                         " at " + singleStadium + ": ");
        int singleRuns = sc.nextInt();

        CricketRunsScored report = new CricketRunsScored(singleBatsman, singleStadium, singleRuns);
        report.printReport();
    }
}