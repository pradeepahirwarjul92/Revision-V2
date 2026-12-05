package com.heg.stackD;

import java.util.Stack;

public class P008_InfixToPostfix {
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

	    static boolean isOperator(char ch) {

	        return ch == '+' || ch == '-' ||
	               ch == '*' || ch == '/' ||
	               ch == '%' || ch == '^';
	    }

	    static String infixToPostfix(String s) {

	        Stack<Character> stack = new Stack<>();

	        StringBuilder result = new StringBuilder();

	        for (int i = 0; i < s.length(); i++) {

	            char ch = s.charAt(i);

	            // Operand
	            if (Character.isLetterOrDigit(ch)) {

	                result.append(ch);

	            }

	            // Opening bracket
	            else if (ch == '(') {

	                stack.push(ch);

	            }

	            // Closing bracket
	            else if (ch == ')') {

	                while (!stack.isEmpty() && stack.peek() != '(') {

	                    result.append(stack.pop());
	                }

	                if (!stack.isEmpty()) {
	                    stack.pop();
	                }

	            }

	            // Operator
	            else if (isOperator(ch)) {

	                while (!stack.isEmpty() &&
	                       stack.peek() != '(' &&
	                       (precedence(stack.peek()) > precedence(ch) ||
	                       (precedence(stack.peek()) == precedence(ch)
	                        && ch != '^'))) {

	                    result.append(stack.pop());
	                }

	                stack.push(ch);
	            }
	        }

	        // Pop remaining operators
	        while (!stack.isEmpty()) {

	            result.append(stack.pop());
	        }

	        return result.toString();
	    }

	    public static void main(String[] args) {

	        String infix = "(A+B)*(C-D)";

	        String postfix = infixToPostfix(infix);

	        System.out.println("Infix:   " + infix);

	        System.out.println("Postfix: " + postfix);
	    }
}
