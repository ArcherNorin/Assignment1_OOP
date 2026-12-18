package models;

public class Point {
    private double x;
    private double y;

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    // constructor having both parameters
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }
    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point dest){
        return Math.sqrt((dest.x - x)*(dest.x - x) + (dest.y - y)*(dest.y - y));
    }

    // toString
    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
