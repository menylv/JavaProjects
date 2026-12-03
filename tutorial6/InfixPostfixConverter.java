import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class InfixPostfixConverter {

    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            default:
                return 0;
        }
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    public static String toPostfix(String infix) {
        // The sample uses an en dash in "8 – 5"; treat it as a normal minus.
        infix = infix.replace('–', '-').replace('−', '-');

        Deque<Character> ops = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();

        int i = 0;
        while (i < infix.length()) {
            char c = infix.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isLetterOrDigit(c)) {
                // read the whole operand (may be several digits)
                int start = i;
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) {
                    i++;
                }
                out.append(infix, start, i).append(' ');
            } else if (c == '(') {
                ops.push(c);
                i++;
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    out.append(ops.pop()).append(' ');
                }
                if (!ops.isEmpty()) {
                    ops.pop(); // discard '('
                }
                i++;
            } else if (isOperator(c)) {
                // left-associative: pop operators of equal or higher precedence
                while (!ops.isEmpty() && ops.peek() != '('
                        && precedence(ops.peek()) >= precedence(c)) {
                    out.append(ops.pop()).append(' ');
                }
                ops.push(c);
                i++;
            } else {
                i++; // ignore anything unexpected
            }
        }

        while (!ops.isEmpty()) {
            char op = ops.pop();
            if (op != '(') {
                out.append(op).append(' ');
            }
        }
        return out.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(toPostfix(line));
        }
        sc.close();
    }
}
