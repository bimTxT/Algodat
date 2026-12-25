# Package `stack`

Implementasi ADT **Stack (LIFO)** berbasis linked node beserta utilitas aplikasi pemrosesan ekspresi matematika.

## Daftar Kelas

| Kelas | Jenis | Deskripsi |
|---|---|---|
| `StackADT` | `interface` | Kontrak operasi LIFO (`push`, `pop`, `top`, `isEmpty`, `size`) |
| `Stack` | `class` | Implementasi `StackADT` berbasis simpul privat `ListNode` |
| `CheckingParenthesis` | `class` | Pemeriksa keseimbangan tanda kurung `()`, `{}`, `[]` |
| `InfixToPostfix` | `class` | Konverter ekspresi infix ke postfix (huruf & angka) |
| `EvaluatingPostfix` | `class` | Evaluator ekspresi postfix digit tunggal (`+ - * / ^`) |

## Method Utama & Kompleksitas

| Kelas / Method | Waktu | Ruang |
|---|---|---|
| `Stack`: `push`, `pop`, `top`, `isEmpty`, `size` | $O(1)$ | $O(1)$ per operasi ($O(n)$ total) |
| `CheckingParenthesis.checkParenthesis(String)` | $O(n)$ | $O(n)$ |
| `InfixToPostfix.convert(String)` | $O(n)$ | $O(n)$ |
| `InfixToPostfix.priority(char)` | $O(1)$ | $O(1)$ |
| `EvaluatingPostfix.calculate(String)` | $O(n)$ | $O(n)$ |

## Contoh Penggunaan

```java
import stack.CheckingParenthesis;
import stack.EvaluatingPostfix;
import stack.InfixToPostfix;
import stack.Stack;

Stack s = new Stack();
s.push("Item-1");
System.out.println(s.pop());                                       // Item-1
System.out.println(CheckingParenthesis.checkParenthesis("{[()]}")); // true
System.out.println(InfixToPostfix.convert("A+B*(C-D)"));           // ABCD-*+
System.out.println(EvaluatingPostfix.calculate("23*54*+9-"));      // 17.0
```
