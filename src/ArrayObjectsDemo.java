public class ArrayObjectsDemo {
    public static void main(String[] args) {
        Circle[] circleArray = createCircleArray(5);
        printCircleArray(circleArray);

        double totalArea = calculateTotalArea(circleArray);
        System.out.println("Общая площадь всех кругов: " + totalArea);
    }

    public static Circle[] createCircleArray(int size) {
        Circle[] array = new Circle[size];
        for (int i = 0; i < array.length; i++) {
            array[i] = new Circle(Math.random() * 10 + 1);
        }
        return array;
    }

    public static void printCircleArray(Circle[] array) {
        System.out.println("Радиус\t\tПлощадь");
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%.2f\t\t%.2f\n",
                    array[i].getRadius(), array[i].getArea());
        }
    }

    public static double calculateTotalArea(Circle[] array) {
        double total = 0;
        for (Circle circle : array) {
            total += circle.getArea();
        }
        return total;
    }
}