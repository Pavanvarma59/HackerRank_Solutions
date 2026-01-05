import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

class Shape {
    int length;
    int breadth;

    // 2-argument constructor
    Shape(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Prints length and breadth
    void area() {
        System.out.println(length + " " + breadth);
    }
}

class Rectangle extends Shape {

    // Forward arguments to superclass
    Rectangle(int length, int breadth) {
        super(length, breadth);
    }

    // Override area to print area of rectangle
    @Override
    void area() {
        System.out.println(length * breadth);
    }
}

public class Solution {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);

        int length = sc.nextInt();
        int breadth = sc.nextInt();

        Shape shape = new Shape(length, breadth);
        Rectangle rectangle = new Rectangle(length, breadth);

        shape.area();
        rectangle.area();
    }
}