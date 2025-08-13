package com.line_comparison;

import java.util.Scanner;

public class LineComparator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Line Comparison Computation Program");
        System.out.println("Co-ordinates for Line 1 :");
        Point p1 = new Point();
        System.out.println("Enter x1");
        p1.x = scanner.nextDouble();
        System.out.println("Enter y1");
        p1.y = scanner.nextDouble();
        Point p2 = new Point();
        System.out.println("Enter x2");
        p2.x = scanner.nextDouble();
        System.out.println("Enter y2");
        p2.y = scanner.nextDouble();


        System.out.println("Co-ordinates for Line 2 :");
        Point p3 = new Point();
        System.out.println("Enter x3");
        p3.x = scanner.nextDouble();
        System.out.println("Enter y3");
        p3.y = scanner.nextDouble();
        Point p4 = new Point();
        System.out.println("Enter x4");
        p4.x = scanner.nextDouble();
        System.out.println("Enter y4");
        p4.y = scanner.nextDouble();

        Line line1 = new Line();
        line1.p1 = p1;
        line1.p2 = p2;
        Double lengthOfLine1 = line1.length();

        Line line2 = new Line();
        line2.p1 = p3;
        line2.p2 = p4;
        Double lengthOfLine2 = line2.length();

        System.out.println("Comparison using compareTo method");
        if (lengthOfLine1.compareTo(lengthOfLine2) == 0) {
            System.out.println("Two lines are equal");
        } else if (lengthOfLine1.compareTo(lengthOfLine2) > 0) {
            System.out.println("Length of Line 1 is greater than Length of Line 2");
        } else {
            System.out.println("Length of Line 1 is less than Length of Line 2");
        }

        System.out.println("Comparison using equals method");
        if (lengthOfLine1.equals(lengthOfLine2)) {
            System.out.println("Two lines are equal");
        } else {
            System.out.println("Two lines are not equal");
        }
    }
}