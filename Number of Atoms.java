
import java.util.*;

class Number of Atoms {
    public String countOfAtoms(String formula) {

        Stack<Map<String, Integer>> stack = new Stack<>();

        stack.push(new TreeMap<>());

        int i = 0;
        int n = formula.length();

        while (i < n) {

            char ch = formula.charAt(i);

            if (ch == '(') {
                stack.push(new TreeMap<>());
                i++;
            }

            else if (ch == ')') {
                Map<String, Integer> map = stack.pop();
                i++;

                int multiplier = 0;

                while (i < n && Character.isDigit(formula.charAt(i))) {
                    multiplier = multiplier * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (multiplier == 0) {
                    multiplier = 1;
                }

                for (String atom : map.keySet()) {
                    int count = map.get(atom) * multiplier;

                    stack.peek().put(
                        atom,
                        stack.peek().getOrDefault(atom, 0) + count
                    );
                }
            }

            else {
                int start = i;
                i++;

                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }

                String atom = formula.substring(start, i);

                int count = 0;

                while (i < n && Character.isDigit(formula.charAt(i))) {
                    count = count * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (count == 0) {
                    count = 1;
                }

                stack.peek().put(
                    atom,
                    stack.peek().getOrDefault(atom, 0) + count
                );
            }
        }

        StringBuilder result = new StringBuilder();

        for (String atom : stack.peek().keySet()) {
            result.append(atom);

            int count = stack.peek().get(atom);

            if (count > 1) {
                result.append(count);
            }
        }

        return result.toString();
    }
}
