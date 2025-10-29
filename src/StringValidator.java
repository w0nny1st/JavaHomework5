class StringValidator {

    // Пользовательское исключение
    public static class ContainsNumberException extends Exception {
        public ContainsNumberException(String message) {
            super(message);
        }
    }

    public static void validateNoNumbers(String input) throws ContainsNumberException {
        if (input == null) {
            return;
        }

        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                throw new ContainsNumberException("Строка не должна содержать число!");
            }
        }

    }

    public static void getUserInputAndValidate() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Введите строку (без чисел): ");
        String userInput = scanner.nextLine();

        try {
            validateNoNumbers(userInput);
            System.out.println("Строка корректна: " + userInput);
        } catch (ContainsNumberException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}