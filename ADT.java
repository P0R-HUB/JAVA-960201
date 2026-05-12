import java.util.*;

public class ADT {

    // ── Q1: Reverse integers using Stack ──────────────────────────────────────
    static void question1(Scanner sc) {
        System.out.print("Enter number of integers: ");
        int n = sc.nextInt();
        Stack<Integer> stack = new Stack<>();
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) stack.push(sc.nextInt());
        System.out.print("Reversed: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            if (!stack.isEmpty()) System.out.print(" ");
        }
        System.out.println();
    }

    // ── Q2: Queue with letters and asterisks ──────────────────────────────────
    static void question2(Scanner sc) {
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter message: ");
        String message = sc.nextLine().trim();
        Queue<Character> queue = new LinkedList<>();
        for (String token : message.split("\\s+")) {
            if (token.equals("*")) { if (!queue.isEmpty()) queue.poll(); }
            else queue.offer(token.charAt(0));
        }
        if (queue.isEmpty()) {
            System.out.println("Nothing");
        } else {
            StringBuilder sb = new StringBuilder();
            for (char c : queue) sb.append(c);
            System.out.println(sb);
        }
    }

    // ── Q3: Binary representation using Stack ─────────────────────────────────
    static void question3(Scanner sc) {
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        Stack<Integer> stack = new Stack<>();
        int temp = n;
        while (temp > 0) { stack.push(temp % 2); temp /= 2; }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) sb.append(stack.pop());
        System.out.println(n + " in binary is: " + sb);
    }

    // ── Q4: Linked List for T-shirt orders ────────────────────────────────────
    static void question4() {
        LinkedList<String> list = new LinkedList<>(
            Arrays.asList("James","Luca","Tang","John","Jane","May","Bee","Jazz"));
        System.out.println("T-shirt order list: " + list);
        for (String name : new String[]{"Luca", "May", "James"}) {
            list.remove(name);
            System.out.println("After removing " + name + ": " + list);
        }
    }

    // ── Q5: Diamond / cross shape ─────────────────────────────────────────────
    static void question5(Scanner sc) {
        System.out.print("Enter a positive odd integer: ");
        int n = sc.nextInt();
        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            int dist = Math.abs(i - mid);
            for (int j = 0; j < dist; j++) System.out.print(" ");
            for (int j = 0; j < n - 2 * dist; j++) System.out.print("+");
            System.out.println();
        }
    }

    // ── Q6 helpers ────────────────────────────────────────────────────────────
    static boolean isOperator(String s) {
        return s.length() == 1 && "+-*/%".contains(s);
    }

    static String prefixToPostfix(String[] tokens) {
        Stack<String> st = new Stack<>();
        for (int i = tokens.length - 1; i >= 0; i--) {
            if (isOperator(tokens[i])) {
                String a = st.pop(), b = st.pop();
                st.push(a + " " + b + " " + tokens[i]);
            } else st.push(tokens[i]);
        }
        return st.pop();
    }

    static String prefixToInfix(String[] tokens) {
        Stack<String> st = new Stack<>();
        for (int i = tokens.length - 1; i >= 0; i--) {
            if (isOperator(tokens[i])) {
                String a = st.pop(), b = st.pop();
                st.push("(" + a + " " + tokens[i] + " " + b + ")");
            } else st.push(tokens[i]);
        }
        return st.pop();
    }

    static int evalPrefix(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (int i = tokens.length - 1; i >= 0; i--) {
            String t = tokens[i];
            if (isOperator(t)) {
                int a = st.pop(), b = st.pop();
                switch (t) {
                    case "+": st.push(a + b); break;
                    case "-": st.push(a - b); break;
                    case "*": st.push(a * b); break;
                    case "/": st.push(a / b); break;
                    case "%": st.push(a % b); break;
                }
            } else st.push(Integer.parseInt(t));
        }
        return st.pop();
    }

    // ── Q6: Prefix expression evaluator ──────────────────────────────────────
    static void question6(Scanner sc) {
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter a prefix expression: ");
        String input = sc.nextLine().trim();
        String[] tokens = input.split("\\s+");
        System.out.println("prefix expression:\n" + input);
        System.out.println("postfix expression:\n" + prefixToPostfix(tokens));
        System.out.println("infix expression:\n" + prefixToInfix(tokens));
        System.out.println("Result = " + evalPrefix(tokens));
    }

    // ── Main ──────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Question 1: Reverse integers using Stack ===");
        question1(sc);

        System.out.println("\n=== Question 2: Queue with asterisk ===");
        question2(sc);

        System.out.println("\n=== Question 3: Binary representation ===");
        question3(sc);

        System.out.println("\n=== Question 4: Linked List T-shirt orders ===");
        question4();

        System.out.println("\n=== Question 5: Diamond shape ===");
        question5(sc);

        System.out.println("\n=== Question 6: Prefix expression evaluator ===");
        question6(sc);

        System.out.println("\n=== Question 7: Generic BasicLinkedList ===");
        BasicLinkedList<String> strList = new BasicLinkedList<>();
        strList.add("Hello"); strList.add("World"); strList.add("Java");
        System.out.print("String list: "); strList.display();
        strList.remove("World");
        System.out.print("After remove World: "); strList.display();

        BasicLinkedList<Integer> intList = new BasicLinkedList<>();
        intList.add(10); intList.add(20); intList.add(30);
        System.out.print("Integer list: "); intList.display();

        sc.close();
    }
}

// ── Q7: Generic BasicLinkedList ───────────────────────────────────────────────
class BasicLinkedList<T> {
    private Node<T> head;

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public void add(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) { head = node; return; }
        Node<T> cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = node;
    }

    public void remove(T data) {
        if (head == null) return;
        if (head.data.equals(data)) { head = head.next; return; }
        Node<T> cur = head;
        while (cur.next != null) {
            if (cur.next.data.equals(data)) { cur.next = cur.next.next; return; }
            cur = cur.next;
        }
    }

    public void display() {
        Node<T> cur = head;
        System.out.print("[");
        while (cur != null) {
            System.out.print(cur.data);
            if (cur.next != null) System.out.print(", ");
            cur = cur.next;
        }
        System.out.println("]");
    }
}
