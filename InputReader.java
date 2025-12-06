import java.util.ArrayList;
import java.util.*;

public class InputReader {
    private Scanner scanner;

    public InputReader() {
        scanner = new Scanner(System.in);
    }

    public String getInput() {
        System.out.print("> ");
        return scanner.nextLine();
    }
} 