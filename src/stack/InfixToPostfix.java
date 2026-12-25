package stack;

/**
 * Utilitas untuk mengonversi ekspresi matematika dari notasi infix ke notasi postfix
 * menggunakan struktur data {@link Stack}.
 */
public class InfixToPostfix {

    private InfixToPostfix() {
        // Kelas utilitas tidak perlu diinstansiasi
    }

    /**
     * Menentukan tingkat prioritas operator aritmatika.
     *
     * @param op karakter operator ({@code +}, {@code -}, {@code *}, {@code /}, {@code ^})
     * @return nilai prioritas (semakin besar semakin tinggi), atau {@code 0} jika bukan operator yang dikenali
     */
    public static int priority(char op) {
        if (op == '+' || op == '-') {
            return 1;
        } else if (op == '*' || op == '/') {
            return 2;
        } else if (op == '^') {
            return 3;
        }
        return 0;
    }

    /**
     * Mengonversi string ekspresi infix menjadi ekspresi postfix.
     * Mendukung operand berupa huruf maupun angka ({@link Character#isLetterOrDigit(char)}).
     *
     * @param exp string ekspresi infix
     * @return string ekspresi postfix, atau string kosong jika {@code exp} bernilai {@code null}
     */
    public static String convert(String exp) {
        if (exp == null) {
            return "";
        }

        Stack stack = new Stack();
        StringBuilder postfix = new StringBuilder();

        String cleaned = exp.replaceAll("\\s+", "");

        for (int i = 0; i < cleaned.length(); i++) {
            char c = cleaned.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                postfix.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && (char) stack.top() != '(') {
                    postfix.append(stack.pop());
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                while (!stack.isEmpty() && (char) stack.top() != '('
                        && (priority((char) stack.top()) > priority(c)
                        || (priority((char) stack.top()) == priority(c) && c != '^'))) {
                    postfix.append(stack.pop());
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            char top = (char) stack.pop();
            if (top != '(') {
                postfix.append(top);
            }
        }

        return postfix.toString();
    }
}
