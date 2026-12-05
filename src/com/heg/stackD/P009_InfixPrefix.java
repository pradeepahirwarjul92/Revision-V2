package com.heg.stackD;

import java.util.Stack;

public class P009_InfixPrefix {

	static int precedence(char ch) {

        switch (ch) {
            case '^':
                return 3;

            case '*':
            case '/':
            case '%':
                return 2;

            case '+':
            case '-':
                return 1;
        }

        return -1;
    }

    static String reverseAndSwap(String s) {

        StringBuilder result = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {

            char ch = s.charAt(i);

            if (ch == '(') {
                result.append(')');
            }
            else if (ch == ')') {
                result.append('(');
            }
            else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    static String infixToPostfix(String s) {

        Stack<Character> stack = new Stack<>();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                result.append(ch);

            }
            else if (ch == '(') {

                stack.push(ch);

            }
            else if (ch == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }

                if (!stack.isEmpty()) {
                    stack.pop();
                }

            }
            else {

                while (!stack.isEmpty() &&
                       stack.peek() != '(' &&
                       (precedence(stack.peek()) > precedence(ch) ||
                       (precedence(stack.peek()) == precedence(ch)
                        && ch == '^'))) {

                    result.append(stack.pop());
                }

                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }

    static String infixToPrefix(String infix) {

        String reversed = reverseAndSwap(infix);

        String postfix = infixToPostfix(reversed);

        return new StringBuilder(postfix).reverse().toString();
    }

    public static void main(String[] args) {

        String infix = "(A+B)*(C-D)";

        String prefix = infixToPrefix(infix);

        System.out.println("Infix:  " + infix);
        System.out.println("Prefix: " + prefix);
    }
}
