class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() { return this.width; }
    public double getHeight() { return this.height; }
    public double getArea() { return this.width * this.height; }
    public double getPerimeter() { return 2 * (this.width + this.height); }

    @Override
    public String toString() {
        return "width=" + this.width + ", height=" + this.height +
                ", area=" + getArea() + ", perimeter=" + getPerimeter();
    }
}

class TestRectangle {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        Rectangle[] rectangles = {r1, r2, r3};
        double maxArea = -1;

        for (int i = 0; i < rectangles.length; i++) {
            System.out.println("Rectangle " + (i + 1) + ": " + rectangles[i].toString());
            if (rectangles[i].getArea() > maxArea) {
                maxArea = rectangles[i].getArea();
            }
        }

        System.out.println();

        int countMax = 0;
        int maxIndex = -1;
        Rectangle maxRect = null;

        for (int i = 0; i < rectangles.length; i++) {
            if (rectangles[i].getArea() == maxArea) {
                countMax++;
                maxIndex = i + 1;
                maxRect = rectangles[i];
            }
        }

        if (countMax > 1) {
            System.out.println("Largest area = " + maxArea + " (Có " + countMax + " hình cùng có diện tích lớn nhất này)");
        } else {
            System.out.println("Largest area = " + maxArea + " (Rectangle " + maxIndex +
                    ": width=" + maxRect.getWidth() + ", height=" + maxRect.getHeight() + ")");
        }
    }
}