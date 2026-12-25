package stack;

/**
 * Utilitas untuk memeriksa keseimbangan tanda kurung {@code ()}, {@code {}}, dan {@code []}
 * pada sebuah ekspresi menggunakan struktur data {@link Stack}.
 */
public class CheckingParenthesis {

    private CheckingParenthesis() {
        // Kelas utilitas tidak perlu diinstansiasi
    }

    /**
     * Memeriksa apakah seluruh pasangan tanda kurung dalam ekspresi sudah cocok dan seimbang.
     *
     * @param exp string ekspresi yang akan diperiksa
     * @return {@code true} jika semua tanda kurung seimbang, {@code false} jika tidak seimbang atau {@code exp} bernilai {@code null}
     */
    public static boolean checkParenthesis(String exp) {
        if (exp == null) {
            return false;
        }

        Stack stack = new Stack();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    return false;
                }

                char buka = (char) stack.pop();

                if (c == ')' && buka != '(') {
                    return false;
                }
                if (c == '}' && buka != '{') {
                    return false;
                }
                if (c == ']' && buka != '[') {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
