package com.heg.stackD;

import java.util.Stack;

public class P007_EvaluatePostfixExpression {
	static int evaluatePostfix(String expression) {

        Stack<Integer> stack = new Stack<>();

        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {

            // If token is a number
            if (token.matches("-?\\d+")) {

                stack.push(Integer.parseInt(token));

            } 
            else {

                // Pop second operand first
                int b = stack.pop();

                // Pop first operand
                int a = stack.pop();

                int result = 0;

                switch (token) {

                    case "+":
                        result = a + b;
                        break;

                    case "-":
                        result = a - b;
                        break;

                    case "*":
                        result = a * b;
                        break;

                    case "/":
                        result = a / b;
                        break;

                    case "%":
                        result = a % b;
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Invalid operator: " + token
                        );
                }

                stack.push(result);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException(
                "Invalid postfix expression"
            );
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String expression = "10 2 8 * + 3 -";

        int answer = evaluatePostfix(expression);

        System.out.println("Postfix: " + expression);

        System.out.println("Result: " + answer);
    }
}
