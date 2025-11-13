public class CircleArrayTest {
    public static void main(String[] args) {
        Circle[] circles = new Circle[5];

        circles[0] = new Circle(3.0);
        circles[1] = new Circle(5.0);
        circles[2] = new Circle(7.0);
        circles[3] = new Circle(4.0);
        circles[4] = new Circle(6.0);

        Circle maxCircle = findMaxAreaCircle(circles);

        System.out.println("Всего создано кругов: " + Circle.getNumberOfObjects());
        System.out.println("Круг с максимальной площадью:");
        System.out.println("Радиус: " + maxCircle.getRadius());
        System.out.println("Площадь: " + maxCircle.getArea());
    }

    public static Circle findMaxAreaCircle(Circle[] circles) {
        Circle maxCircle = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > maxCircle.getArea()) {
                maxCircle = circles[i];
            }
        }
        return maxCircle;
    }
}