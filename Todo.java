import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Todo {
    static Path file = Paths.get("todos.txt");

    static List<String> load() throws IOException {
        if (!Files.exists(file)) return new ArrayList<>();
        return new ArrayList<>(Files.readAllLines(file));
    }

    static void save(List<String> list) throws IOException {
        Files.write(file, list);
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        List<String> todos = load();
        while (true) {
            System.out.print("\n[a]dd  [l]ist  [d]one #  [r]emove #  [q]uit: ");
            String c = sc.nextLine().trim();
            if (c.equals("q")) { save(todos); break; }
            if (c.equals("l")) {
                for (int i = 0; i < todos.size(); i++) System.out.println((i+1) + ". " + todos.get(i));
            } else if (c.equals("a")) {
                System.out.print("Task: "); todos.add("[ ] " + sc.nextLine());
            } else if (c.equals("d")) {
                System.out.print("#: "); int i = Integer.parseInt(sc.nextLine()) - 1;
                if (i >= 0 && i < todos.size()) todos.set(i, todos.get(i).replace("[ ]", "[x]"));
            } else if (c.equals("r")) {
                System.out.print("#: "); int i = Integer.parseInt(sc.nextLine()) - 1;
                if (i >= 0 && i < todos.size()) todos.remove(i);
            }
            save(todos);
        }
    }
}