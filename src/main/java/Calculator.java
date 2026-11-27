import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }

    private static void run(Scanner scanner) {
        double result = 0.0;
        boolean waitingForFirstNumber = true;
        String operation = null;

        System.out.println("Калькулятор. C — сброс, S — выход. Дробные числа вводите через точку.");
        while (true) {
            printPrompt(waitingForFirstNumber, operation);
            if (!scanner.hasNext()) {
                System.out.println("\nВвод завершён.");
                return;
            }

            String input = scanner.next();
            if (input.equalsIgnoreCase("S")) {
                System.out.println("Работа калькулятора завершена.");
                return;
            }

            if (input.equalsIgnoreCase("C")) {
                result = 0.0;
                waitingForFirstNumber = true;
                operation = null;
                System.out.println("Результат сброшен до 0.0.");
                continue;
            }

            if (!waitingForFirstNumber && operation == null) {
                if (input.length() == 1 && "+-*/".contains(input)) {
                    operation = input;
                } else {
                    System.out.println("Ошибка: неподдерживаемая операция «" + input + "».");
                }
                continue;
            }

            Double operand = parseNumber(input);
            if (operand == null) {
                System.out.println("Ошибка: введите корректное число, например -12.5.");
                continue;
            }

            if (waitingForFirstNumber) {
                result = operand;
                waitingForFirstNumber = false;
                continue;
            }

            if (operation.equals("/") && operand == 0.0) {
                System.out.println("Ошибка: делить на ноль нельзя. Текущий результат: " + result);
            } else {
                double newResult = calculate(result, operation, operand);
                if (Double.isFinite(newResult)) {
                    result = newResult;
                    System.out.println("Результат: " + result);
                } else {
                    System.out.println("Ошибка: результат выходит за пределы типа double.");
                    System.out.println("Текущий результат: " + result);
                }
            }
            operation = null;
        }
    }

    private static double calculate(double currentResult, String operation, double operand) {
        return switch (operation) {
            case "+" -> currentResult + operand;
            case "-" -> currentResult - operand;
            case "*" -> currentResult * operand;
            case "/" -> currentResult / operand;
            default -> throw new IllegalArgumentException("Неподдерживаемая операция: " + operation);
        };
    }

    private static Double parseNumber(String input) {
        try {
            double number = Double.parseDouble(input);
            return Double.isFinite(number) ? number : null;
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private static void printPrompt(boolean waitingForFirstNumber, String operation) {
        if (waitingForFirstNumber) {
            System.out.print("Введите первое число: ");
        } else if (operation == null) {
            System.out.print("Операция (+, -, *, /, C, S): ");
        } else {
            System.out.print("Введите второе число: ");
        }
    }
}
