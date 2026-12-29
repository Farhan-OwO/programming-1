class Point {

    double x,y;

    Point (double x, double y) {
        this.x = x;
        this.y = y;
    }

    double squareDistance(){
        return this.x*this.x + this.y*this.y;
    }

    public String toString() {
        return "Point(" + this.x + ", " + this.y + ")";
    }


    
    
}

class BunchOfPoints{
    Point[] points;

    BunchOfPoints(int n) {
        this.points = new Point[n];
    }
    Point getPoint(int i) {
        return this.points[i];
    }
        void setPoint(int i, double newx, double newy) {
        this.points[i] = new Point(newx, newy);
    }
    int numberFurtherThan(double squaredDistance) {
        int count = 0;
        for (Point p : this.points) {
            if (p != null && p.squareDistance() > squaredDistance) {
                count++;
            }
        }
        return count;
    }
}

class TestBunchOfPoints {
    public static void main(String[] args) {
        BunchOfPoints bunch = new BunchOfPoints(10);
        bunch.setPoint(0, 0.5, -12.0);
        bunch.setPoint(1, 5.5, 12.0);
        bunch.setPoint(2, 2.5, -12.0);
        bunch.setPoint(3, 6.5, 12.0);
        bunch.setPoint(4, -10.5, -7.0);
        bunch.setPoint(5, -9.3, 1.9);
        bunch.setPoint(6, 0.5, -4.3);
        bunch.setPoint(7, 2.5, 13.0);
        bunch.setPoint(8, 5.5, -12.0);

        System.out.println(bunch.numberFurtherThan(160.0));
    }
}