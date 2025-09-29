/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10452402prog6112test;

/**
 *
 * @author sohan
 */
public class CricketRunsScored extends Cricket {

    // Constructor
    public CricketRunsScored(String batsmanName, String stadiumName, int runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    // Report
    public void printReport() {
        System.out.println("\nBatsman Runs Scored Report");
        System.out.println("***************************");
        System.out.println("Cricket Player : " + getBatsman());
        System.out.println("Stadium : " + getStadium());
        System.out.println("Total Runs Scored : " + getRunsScored());
    }
}
