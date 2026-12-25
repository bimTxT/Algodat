import stack.CheckingParenthesis;
import stack.EvaluatingPostfix;
import stack.InfixToPostfix;
import stack.Stack;

/**
 * Demo penggunaan package {@code stack}.
 */
public class MainStack {
    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO STACK ===");

        System.out.println("\n1. Operasi Dasar Stack (LIFO):");
        Stack stack = new Stack();
        System.out.println("Stack awal kosong? : " + stack.isEmpty());
        stack.push("Struktur Data");
        stack.push("Algoritma");
        stack.push("Graf");
        System.out.println("Ukuran stack       : " + stack.size());
        System.out.println("Elemen teratas     : " + stack.top());
        System.out.println("Pop elemen         : " + stack.pop());
        System.out.println("Top setelah pop    : " + stack.top() + " (size=" + stack.size() + ")");

        System.out.println("\n2. CheckingParenthesis:");
        String balanced = "{[a + (b * c)] - d}";
        String unbalanced = "{[(a + b])}";
        System.out.println("'" + balanced + "' -> " + CheckingParenthesis.checkParenthesis(balanced));
        System.out.println("'" + unbalanced + "' -> " + CheckingParenthesis.checkParenthesis(unbalanced));

        System.out.println("\n3. InfixToPostfix:");
        String infix1 = "A + B * (C - D)";
        String infix2 = "3 + 4 * 2 / (1 - 5)^2";
        System.out.println("'" + infix1 + "' -> " + InfixToPostfix.convert(infix1));
        System.out.println("'" + infix2 + "' -> " + InfixToPostfix.convert(infix2));

        System.out.println("\n4. EvaluatingPostfix:");
        String postfix1 = "23*54*+9-";
        String postfix2 = "23^4+";
        System.out.println("'" + postfix1 + "' = " + EvaluatingPostfix.calculate(postfix1));
        System.out.println("'" + postfix2 + "' = " + EvaluatingPostfix.calculate(postfix2));
    }
}
