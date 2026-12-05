package com.heg.stackD;

import java.util.Stack;

public class P013_SimplifyUnixPath {
	 public static String simplifyPath(String path) {

	        Stack<String> stack = new Stack<>();

	        // Split path using /
	        String[] parts = path.split("/");

	        for (String part : parts) {

	            // Ignore empty and current directory
	            if (part.equals("") || part.equals(".")) {
	                continue;
	            }

	            // Move to parent directory
	            else if (part.equals("..")) {

	                if (!stack.isEmpty()) {
	                    stack.pop();
	                }
	            }

	            // Valid directory name
	            else {
	                stack.push(part);
	            }
	        }

	        // Build simplified path
	        StringBuilder result = new StringBuilder();

	        for (String dir : stack) {
	            result.append("/");
	            result.append(dir);
	        }

	        // Root directory
	        if (result.length() == 0) {
	            return "/";
	        }

	        return result.toString();
	    }

	    public static void main(String[] args) {

	        String path = "/a/./b/../../c/";

	        String result = simplifyPath(path);

	        System.out.println("Simplified Path: " + result);
	    }
}
