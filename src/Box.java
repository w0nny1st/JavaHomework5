class Box<T, U, V> {
    private T firstItem;
    private U secondItem;
    private V thirdItem;

    public Box(T firstItem, U secondItem, V thirdItem) {
        this.firstItem = firstItem;
        this.secondItem = secondItem;
        this.thirdItem = thirdItem;
    }

    public T getFirstItem() {
        return firstItem;
    }

    public U getSecondItem() {
        return secondItem;
    }

    public V getThirdItem() {
        return thirdItem;
    }

    public float calculateSum() {
        float sum = 0.0f;

        if (firstItem instanceof Number) {
            sum += ((Number) firstItem).floatValue();
        }

        if (secondItem instanceof Number) {
            sum += ((Number) secondItem).floatValue();
        }

        if (thirdItem instanceof Number) {
            sum += ((Number) thirdItem).floatValue();
        }
        return sum;
    }
}