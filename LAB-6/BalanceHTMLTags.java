import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class BalanceHTMLTags {

    // Matches <p>, </p>, </ p>, <B> ... tolerant of spaces and letter case
    private static final Pattern TAG =
            Pattern.compile("<\\s*(/?)\\s*([a-zA-Z]+)\\s*>");

    public static boolean isBalanced(String html) {
        Deque<String> stack = new ArrayDeque<>();
        Matcher m = TAG.matcher(html);

        while (m.find()) {
            boolean closing = !m.group(1).isEmpty();
            String name = m.group(2).toLowerCase();

            if (!(name.equals("p") || name.equals("b")
                    || name.equals("i") || name.equals("u"))) {
                continue; // only the four listed tags are checked
            }

            if (!closing) {
                stack.push(name);
            } else {
                if (stack.isEmpty() || !stack.pop().equals(name)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder html = new StringBuilder();
        while (sc.hasNextLine()) {
            html.append(sc.nextLine()).append(' ');
        }
        System.out.println(isBalanced(html.toString()) ? "Balance" : "Not balance");
        sc.close();
    }
}
