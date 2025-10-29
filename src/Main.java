import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //  Использование первого метода
        String[] stringArray = {"A", "B", "C", "D"};
        System.out.println("До замены: " + Arrays.toString(stringArray));
        ArrayUtils.swapElements(stringArray, 1, 2);
        System.out.println("После замены: " + Arrays.toString(stringArray));

        // Использование второго метода
        Box<String, Integer, Float> box1 = new Box<>("Hello", 10, 5.5f);
        Box<Integer, Double, String> box2 = new Box<>(20, 3.14, "World");
        Box<Float, String, Integer> box3 = new Box<>(2.5f, "Test", 30);

        float totalSum = box1.calculateSum() + box2.calculateSum() + box3.calculateSum();

        System.out.println("\nСумма чисел из коробки 1: " + box1.calculateSum());
        System.out.println("Сумма чисел из коробки 2: " + box2.calculateSum());
        System.out.println("Сумма чисел из коробки 3: " + box3.calculateSum());
        System.out.println("Общая сумма всех чисел: " + totalSum);

        // Использлование третьего метода
        try {
            StringValidator.validateNoNumbers("Hello World");
            System.out.println("\nТест пройден: 'Hello World' - корректная строка");
        } catch (StringValidator.ContainsNumberException e) {
            System.out.println("Тест не пройден: " + e.getMessage());
        }
        StringValidator.getUserInputAndValidate();
    }

}