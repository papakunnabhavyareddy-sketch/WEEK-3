import java.util.ArrayDeque;
import java.util.Deque;

class Parsing A Boolean Expression{
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == ',') {
                continue;
            }

            if (ch != ')') {
                stack.push(ch);
            } else {
                boolean hasTrue = false;
                boolean hasFalse = false;

                while (!stack.isEmpty() && stack.peek() != '(') {
                    char val = stack.pop();
                    if (val == 't') {
                        hasTrue = true;
                    } else if (val == 'f') {
                        hasFalse = true;
                    }
                }

              
                stack.pop();

                
                char op = stack.pop();
                char evaluated;

                if (op == '!') {
                    evaluated = hasTrue ? 'f' : 't';
                } else if (op == '&') {
                    evaluated = hasFalse ? 'f' : 't';
                } else { // '|'
                    evaluated = hasTrue ? 't' : 'f';
                }

                stack.push(evaluated);
            }
        }

        return stack.pop() == 't';
    }
}