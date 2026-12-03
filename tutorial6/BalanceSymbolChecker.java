import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class BalanceSymbolChecker {

    private static final String NO_END_ERROR =
            "ERROR: no END OF STRING in the expression";

    public static String check(String input) {
        String text = input.trim();
        if (!text.endsWith(";")) {
            return NO_END_ERROR;
        }

        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) {
                    return "Unbalance";
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[')) {
                    return "Unbalance";
                }
            }
            // any other character is ignored
        }
        return stack.isEmpty() ? "Balance" : "Unbalance";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(check(line));
        }
        sc.close();
    }
}
