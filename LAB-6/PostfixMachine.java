import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class PostfixMachine {

    private static final String NO_END_ERROR =
            "ERROR: no END OF STRING in the expression";

    public static String evaluate(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        Deque<Integer> stack = new ArrayDeque<>();
        boolean ended = false;

        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }
            if (token.equals(";")) {
                ended = true;
                break;
            }
            if (token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0) {
                if (stack.size() < 2) {
                    return "ERROR: invalid expression";
                }
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                switch (token.charAt(0)) {
                    case '+':
                        stack.push(operand1 + operand2);
                        break;
                    case '-':
                        stack.push(operand1 - operand2);
                        break;
                    case '*':
                        stack.push(operand1 * operand2);
                        break;
                    default:
                        if (operand2 == 0) {
                            return "ERROR: division by zero";
                        }
                        stack.push(operand1 / operand2);
                }
            } else {
                try {
                    stack.push(Integer.parseInt(token));
                } catch (NumberFormatException e) {
                    return "ERROR: invalid token " + token;
                }
            }
        }

        if (!ended) {
            return NO_END_ERROR;
        }
        if (stack.size() != 1) {
            return "ERROR: invalid expression";
        }
        return String.valueOf(stack.pop());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(evaluate(line));
        }
        sc.close();
    }
}
