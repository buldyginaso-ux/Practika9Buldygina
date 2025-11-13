public class StaticTest {
    int instanceVar = 10;
    static int staticVar = 20;

    public static void main(String[] args) {
        StaticTest obj = new StaticTest();

        System.out.println("Доступ через объект:");
        System.out.println("instanceVar: " + obj.instanceVar);
        System.out.println("staticVar: " + obj.staticVar);

        System.out.println("\nДоступ через класс:");
        System.out.println("staticVar: " + StaticTest.staticVar);

        obj.instanceMethod();
        StaticTest.staticMethod();
    }

    public void instanceMethod() {
        System.out.println("Вызван метод экземпляра");
        System.out.println("Могу использовать: " + instanceVar + " и " + staticVar);
    }

    public static void staticMethod() {
        System.out.println("Вызван статический метод");
        System.out.println("Могу использовать только: " + staticVar);
    }
}