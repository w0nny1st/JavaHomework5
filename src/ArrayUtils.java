class ArrayUtils {
    public static <T> void swapElements(T[] array, int index1, int index2) {
        if (array == null) {
            System.out.println("Массив не может быть null");
        }
        if (index1 < 0 || index1 >= array.length || index2 < 0 || index2 >= array.length) {
            System.out.println("Индексы выходят за границы массива");
        }

        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }
}