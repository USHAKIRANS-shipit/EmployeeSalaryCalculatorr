package EmployeeSalaryCalculator;

import java.util.Scanner;

public class EmployeeSalaryCalculatorr {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Employee details
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        // Basic salary
        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        if (basic < 0) {
            System.out.println("Invalid Salary!");
            sc.close();
            return;
        }

        // Calculate allowances
        double hra = basic * 20 / 100;
        double da = basic * 10 / 100;

        // Calculate gross salary
        double gross = basic + hra + da;

        // Calculate deductions
        double pf = basic * 12 / 100;
        double tax = gross * 5 / 100;

        double deductions = pf + tax;

        // Calculate net salary
        double net = gross - deductions;

        // Display salary details
        System.out.println("\n===== EMPLOYEE SALARY SLIP =====");

        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);

        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);

        System.out.println("-------------------------------");

        System.out.println("Gross Salary: " + gross);
        System.out.println("PF Deduction: " + pf);
        System.out.println("Tax Deduction: " + tax);
        System.out.println("Total Deductions: " + deductions);

        System.out.println("-------------------------------");

        System.out.println("Net Salary: Rs.%.2f%n" + net);

        sc.close();
    }
}
