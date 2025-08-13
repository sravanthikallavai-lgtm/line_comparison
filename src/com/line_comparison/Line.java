package com.line_comparison;

public class Line {
    Point p1;
    Point p2;

    Double length() {
        return Math.sqrt(Math.pow((p2.x - p1.x), 2) + (Math.pow((p2.y - p1.y), 2)));
    }
}
