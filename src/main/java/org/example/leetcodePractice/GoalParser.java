package org.example.leetcodePractice;

public class GoalParser {
    public static void main(String[] args) {
        String command = "(al)G(al)()()G";
        System.out.println(interpret(command));
    }
    public static String interpret(String command) {
        StringBuffer sb = new StringBuffer();
        for(int i = 0; i<command.length();i++)
        {
            if(command.charAt(i)=='G')
            {
                sb.append("G");
            }
            else if(command.charAt(i)=='(' && command.charAt(i+1)==')')
            {
                sb.append("o");
            }
            else if (command.charAt(i)=='(' && command.charAt(i+1)=='a' &&
                    command.charAt(i+2)=='l' && command.charAt(i+3)==')')
            {
                sb.append("al");
            }
        }
        return sb.toString();
    }
}
