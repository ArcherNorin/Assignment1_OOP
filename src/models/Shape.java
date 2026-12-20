package models;

import java.util.ArrayList;
import java.util.List;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private final List<Point> list = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        list.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double sum = 0;
        int len = list.size();
        for (int i = 0; i < len; i++) {
            sum += list.get(i).distance(list.get((i + 1) % len));
        }
        return sum;
    }

    // getAverageSide()
    public double getAverageSide() {
        return calculatePerimeter() / list.size();
    }

    // getLongestSide()
    public double getLongestSide() {
        double theLongestSide = 0;
        int len = list.size();
        for (int i = 0; i < len; i++) {
            double side = list.get(i).distance(list.get((i + 1) % len));
            if (side > theLongestSide) {
                theLongestSide = side;
            }
        }
        return theLongestSide;
    }
}