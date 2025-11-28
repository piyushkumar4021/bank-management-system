import java.util.Scanner;

public class ConsoleReader {
    private final Scanner scanner;
    private final ConsolePrinter printer;

    public ConsoleReader(Scanner scanner, ConsolePrinter printer) {
        this.scanner = scanner;
        this.printer = printer;
    }

    public int readInt() {
        return readInt("", "");
    }

    public int readInt(String message) {
        return readInt(message, "");
    }

    public int readInt(String message, String errorMessage) {
        if (errorMessage == null || errorMessage.equals(""))
            errorMessage = "Invalid input";

        int choice;
        while (true) {
            try {
                printer.print(message);
                choice = Integer.parseInt(scanner.nextLine());
                break;
            } catch (Exception ex) {
                System.out.println(errorMessage);
            }
        }

        return choice;
    }

    public String readLine() {
        return readLine("");
    }

    public String readLine(String message) {
        printer.print(message);
        return scanner.nextLine();
    }
}
