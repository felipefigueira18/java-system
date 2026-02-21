
import java.io.*;
import java.net.*;
import java.util.*;

public class HtmlAnalyzer {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("URL connection error");
            return;
        }

        try {
            URL url = new URL(args[0]);
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(url.openStream()));

            Stack<String> stack = new Stack<>();
            String line;

            int depth = 0;
            int maxDepth = -1;
            String result = null;

            while ((line = reader.readLine()) != null) {

                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith("</") && line.endsWith(">")) {

                    String tag = line.substring(2, line.length() - 1);

                    if (stack.isEmpty() || !stack.peek().equals(tag)) {
                        System.out.println("malformed HTML");
                        return;
                    }

                    stack.pop();
                    depth--;
                }

                else if (line.startsWith("<") && line.endsWith(">")) {

                    String tag = line.substring(1, line.length() - 1);
                    stack.push(tag);
                    depth++;
                }

                else {
                    if (depth > maxDepth) {
                        maxDepth = depth;
                        result = line;
                    }
                }
            }

            if (!stack.isEmpty()) {
                System.out.println("malformed HTML");
                return;
            }

            if (result != null)
                System.out.println(result);

        } catch (Exception e) {
            System.out.println("URL connection error");
        }
    }
}
