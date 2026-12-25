package stack;

/**
 * Utilitas untuk mengevaluasi ekspresi aritmatika dalam notasi postfix
 * menggunakan struktur data {@link Stack}.
 */
public class EvaluatingPostfix {

    private EvaluatingPostfix() {
        // Kelas utilitas tidak perlu diinstansiasi
    }

    /**
     * Menghitung hasil evaluasi dari ekspresi postfix dengan operand digit tunggal (0-9).
     * Operator yang didukung: {@code +}, {@code -}, {@code *}, {@code /}, dan {@code ^}.
     *
     * @param exp string ekspresi postfix
     * @return hasil evaluasi dalam tipe {@code double}
     * @throws IllegalArgumentException jika ekspresi kosong/null, operand tidak cukup, atau operator tidak valid
     * @throws ArithmeticException      jika terjadi pembagian dengan nol
     */
    public static double calculate(String exp) {
        if (exp == null || exp.trim().isEmpty()) {
            throw new IllegalArgumentException("Ekspresi postfix tidak boleh null atau kosong.");
        }

        Stack stack = new Stack();
        String cleaned = exp.replaceAll("\\s+", "");

        for (int i = 0; i < cleaned.length(); i++) {
            char c = cleaned.charAt(i);

            if (Character.isDigit(c)) {
                stack.push((double) (c - '0'));
            } else {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Ekspresi postfix tidak valid: operand kurang untuk operator '" + c + "'.");
                }
                double b = (double) stack.pop();
                double a = (double) stack.pop();
                double hasil;

                if (c == '+') {
                    hasil = a + b;
                } else if (c == '-') {
                    hasil = a - b;
                } else if (c == '*') {
                    hasil = a * b;
                } else if (c == '/') {
                    if (b == 0.0) {
                        throw new ArithmeticException("Pembagian dengan nol pada ekspresi postfix.");
                    }
                    hasil = a / b;
                } else if (c == '^') {
                    hasil = Math.pow(a, b);
                } else {
                    throw new IllegalArgumentException("Operator tidak dikenali: '" + c + "'.");
                }

                stack.push(hasil);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Ekspresi postfix tidak valid: sisa operand di stack = " + stack.size());
        }

        return (double) stack.pop();
    }
}
