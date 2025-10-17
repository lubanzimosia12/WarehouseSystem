package com.mycompany.warehousereportingsystem;

import java.util.Scanner;

public class WarehouseReportingSystem {

    private static final int WEEKS = 4;
    private String[] categories = {"Shoes", "T-shirts", "Hats"};
    private int[][] stock; // rows = categories, cols = weeks

    public WarehouseReportingSystem() {
        stock = new int[categories.length][WEEKS];
    }

    public void inputStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of items received for each category per week:");

        for (int i = 0; i < categories.length; i++) {
            System.out.println("\nCategory: " + categories[i]);
            for (int week = 0; week < WEEKS; week++) {
                while (true) {
                    System.out.print("Week " + (week + 1) + ": ");
                    if (scanner.hasNextInt()) {
                        int qty = scanner.nextInt();
                        if (qty >= 0) {
                            stock[i][week] = qty;
                            break;
                        } else {
                            System.out.println("Quantity cannot be negative. Try again.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.next(); // discard invalid input
                    }
                }
            }
        }
    }

    public int[] calculateWeeklyTotals() {
        int[] weeklyTotals = new int[WEEKS];
        for (int week = 0; week < WEEKS; week++) {
            int total = 0;
            for (int cat = 0; cat < categories.length; cat++) {
                total += stock[cat][week];
            }
            weeklyTotals[week] = total;
        }
        return weeklyTotals;
    }

    public void generateReport() {
        System.out.println("\nWAREHOUSE STOCK REPORT");
        System.out.printf("%-15s", "Category");
        for (int week = 1; week <= WEEKS; week++) {
            System.out.printf("Week%-5d", week);
        }
        System.out.printf("%10s\n", "Total");

        System.out.println("--------------------------------------------------------");

        // Category rows
        for (int i = 0; i < categories.length; i++) {
            int categoryTotal = 0;
            System.out.printf("%-15s", categories[i]);
            for (int week = 0; week < WEEKS; week++) {
                System.out.printf("%-10d", stock[i][week]);
                categoryTotal += stock[i][week];
            }
            System.out.printf("%10d\n", categoryTotal);
        }

        // Weekly totals row
        int[] weeklyTotals = calculateWeeklyTotals();
        System.out.printf("%-15s", "Weekly Total");
        for (int week = 0; week < WEEKS; week++) {
            System.out.printf("%-10d", weeklyTotals[week]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        WarehouseReportingSystem system = new WarehouseReportingSystem();
        system.inputStock();
        system.generateReport();
    }
}
